package com.zubair.recipesdiary;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.google.gson.JsonArray;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.Fragment_Chef_About.CHEF_KEY_REG_USERNAME;

public class Fragment_Chef_Recpies_Video extends Fragment {

    private static final String Recipes_video_url="https://unplumed-masks.000webhostapp.com/recipesdiary/fatch_recipes_video_youtube_url.php";
    RecyclerView recyclerView;
    List<Chef_Recipes_Youtube_DataSetList> dataSetLists;
    SharedPreferences sharedPreferences;
    TextView chefregnamesfetchreg;


    View v;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v = inflater.inflate(R.layout.fragment_chef_recipes_video,container,false);
        recyclerView =v.findViewById(R.id.youtuberecyclereview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setHasFixedSize(true);

        chefregnamesfetchreg =(TextView) v.findViewById(R.id.chef_reg_name_video);
        sharedPreferences =this.getActivity().getSharedPreferences("chef_reg_pref",Context.MODE_PRIVATE);
        chefregnamesfetchreg.setText(sharedPreferences.getString(CHEF_KEY_REG_USERNAME,""));


        dataSetLists = new ArrayList<>();
        loadRecipesvideourl();

        return v;




    }

    private void loadRecipesvideourl() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Recipes_video_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                dataSetLists.add(new Chef_Recipes_Youtube_DataSetList(

                                        recipes.getInt("chef_recipes_video_id"),
                                        recipes.getString("recipe_video_url")

                                        ));
                            }
                            YouTubeAdapter adapter = new YouTubeAdapter(getActivity(), dataSetLists);
                            recyclerView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("chef_registrations_name",chefregnamesfetchreg.getText().toString().trim());
                return params;
            }
        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);

    }


}
