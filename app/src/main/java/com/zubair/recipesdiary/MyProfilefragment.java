package com.zubair.recipesdiary;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class MyProfilefragment extends Fragment {
    View v;
    private static final String USER_PROFILE_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/use_profile_datafatch.php";
    User_Profile_Adapter adapter;
    List<User_Profile_List> user_profile_lists;
    SharedPreferences sharedPreferences;
    TextView user_profile_regname;
    RecyclerView recyclerView;


    FragmentTransaction fragmentTransaction;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v =inflater.inflate(R.layout.myprofilefrag,container,false);
        user_profile_regname =(TextView) v.findViewById(R.id.user_registration_profile);

        recyclerView = v.findViewById(R.id.user_recylcerView_profile);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        sharedPreferences = this.getActivity().getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        user_profile_regname.setText(sharedPreferences.getString(KEY_USERNAME,""));

        user_profile_lists =new ArrayList<>();

        load_user_profile();



        return v;
    }

    private void load_user_profile() {
        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.POST, USER_PROFILE_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject user = array.getJSONObject(i);
                                user_profile_lists.add(new User_Profile_List(

                                        user.getInt("user_profile_id"),
                                        user.getString("user_name"),
                                        user.getString("user_email"),
                                        user.getString("user_dob"),
                                        user.getString("user_habits"),
                                        user.getString("user_education"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/"+user.getString("user_image")

                                ));
                            }
                            adapter = new User_Profile_Adapter(getActivity(),user_profile_lists);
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
                params.put("user_registration_name",user_profile_regname.getText().toString().trim());
                return params;
            }

        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);



    }


}
