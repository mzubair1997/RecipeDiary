package com.zubair.recipesdiary;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.zubair.recipesdiary.Bookmarked_Recipes.User_Bookmarked_Adapter;
import com.zubair.recipesdiary.Bookmarked_Recipes.User_Bookmarked_Recipes;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;


public class User_Following_Fragment extends Fragment {
    private String Following_URL ="https://unplumed-masks.000webhostapp.com/recipesdiary/user_following_chef_datafatch.php";
    User_Following_RecyclerView_adapter adapter;
    RecyclerView recyclerView;
    ArrayList<User_Chef_Following_List> user_chef_following_lists;
    GridView gridView;
    SharedPreferences sharedPreferences;
    private TextView user_regr_name;
    View v;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v = inflater.inflate(R.layout.user_following_fragment,container,false);


        recyclerView = (RecyclerView) v.findViewById(R.id.userfollowing_gird_recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        user_chef_following_lists = new ArrayList<>();
        User_following_chef_Data();



        user_regr_name = (TextView) v.findViewById(R.id.user_regr_name);
        sharedPreferences = this.getActivity().getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        user_regr_name.setText(sharedPreferences.getString(KEY_USERNAME,""));


        return v;
    }

    private void User_following_chef_Data() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Following_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject following = array.getJSONObject(i);
                                user_chef_following_lists.add(new User_Chef_Following_List(

                                       following.getInt("following_id"),
                                        following.getString("chef_registration_name"),
                                        following.getString("chef_name"),
                                        following.getString("email"),
                                        following.getString("date_of_birth"),
                                        following.getString("skills"),
                                        following.getString("experience"),
                                        following.getString("education"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/"+following.getString("image")
                                ));
                            }
                            adapter = new User_Following_RecyclerView_adapter(getActivity(),user_chef_following_lists);
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
               params.put("user_registration_name",user_regr_name.getText().toString().trim());
                return params;
            }

        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);
    }



}
