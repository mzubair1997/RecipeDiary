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
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.request.Request;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.Chef_Recipes.CHEF_USERNAME;
import static com.zubair.recipesdiary.Fragment_Chef_About.CHEF_KEY_REG_USERNAME;


public class Fragment_Chef_Recipes_List extends Fragment {

    private static final String Recipes_url="https://unplumed-masks.000webhostapp.com/recipesdiary/recipes_listview_fatch_image_and_name.php";
    List<Recipes_list> recipes_lists;
    RecyclerView recyclerView;
    View v;
    SharedPreferences sharedPreferences;


    TextView chefregnamesfetch;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v = inflater.inflate(R.layout.fragmanet_chef_recipes_list,container,false);
        recyclerView = v.findViewById(R.id.recylcerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        chefregnamesfetch =(TextView) v.findViewById(R.id.fetchchefregistrationname);
        sharedPreferences =this.getActivity().getSharedPreferences("chef_reg_pref",Context.MODE_PRIVATE);
        chefregnamesfetch.setText(sharedPreferences.getString(CHEF_KEY_REG_USERNAME,""));



        recipes_lists = new ArrayList<>();

        loadRecipes();

        return v;
    }

    private void loadRecipes(){
        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.POST, Recipes_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                recipes_lists.add(new Recipes_list(

                                        recipes.getInt("recipe_id"),
                                        recipes.getString("recipe_name"),
                                        recipes.getString("preparation_time"),
                                        recipes.getString("cooking_time"),
                                        recipes.getString("serves"),
                                        recipes.getString("ingredients"),
                                        recipes.getString("method"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/"+recipes.getString("image")
                                        ));
                            }
                            Recipes_listview_adapter adapter = new Recipes_listview_adapter(getActivity(), recipes_lists);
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
            params.put("chef_registration_name",chefregnamesfetch.getText().toString().trim());
            return params;
        }

        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);
    }


}
