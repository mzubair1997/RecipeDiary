package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.SearchView;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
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

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;


public class Chef_CRUD_Recipes_Videos extends AppCompatActivity {
    private static final String CRUD_Recipes_video_url="https://unplumed-masks.000webhostapp.com/recipesdiary/curd_recipe_video_url_fatch.php";
    List<Chef_CRUD_Video_Recipe_List> videolist;
    RecyclerView recyclerView;
    TextView fatchregnames;
    SharedPreferences sharedPreferences;
    SearchView searchView;

    FloatingActionButton uploaded_video;

    Chef_CRUD_Recipe_Video_Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__crud__recipes__videos);
        getSupportActionBar().setTitle("CURD Recipes Video URL");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = (RecyclerView) findViewById(R.id.recylcerView_curdrecipe_video);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        uploaded_video =( FloatingActionButton) findViewById(R.id.fab);
        uploaded_video.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent recipevideo = new Intent(Chef_CRUD_Recipes_Videos.this,Upload_Recipes_video.class);
                startActivity(recipevideo);
            }
        });


        videolist = new ArrayList<>();

        fatchregnames= (TextView) findViewById(R.id.chef_registration_fatch_data_video);
        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        fatchregnames.setText(sharedPreferences.getString(CHEF_KEY_USERNAME,""));
        fatch_video_url();

    }

    private void fatch_video_url() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, CRUD_Recipes_video_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                videolist.add(new Chef_CRUD_Video_Recipe_List(
                                   recipes.getInt("recipe_video_id"),
                                   recipes.getString("recipe_video_name"),
                                   recipes.getString("recipe_video_url")

                                ));
                                }
                            adapter = new Chef_CRUD_Recipe_Video_Adapter(Chef_CRUD_Recipes_Videos.this,videolist);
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
                Map<String,String> params = new HashMap<String, String>();
                params.put("chef_registration_name",fatchregnames.getText().toString().trim());
                return params;
            }

        };

        Volley.newRequestQueue(getApplicationContext()).add(stringRequest);


    }
}
