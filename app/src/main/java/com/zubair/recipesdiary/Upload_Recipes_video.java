package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;


public class Upload_Recipes_video extends AppCompatActivity implements View.OnClickListener {
    private final String Chef_Recipes_Youtube_Video_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/chef_recipes_upload_video.php";

    SharedPreferences sharedPreferences;

    private Button uploadVideo;
    EditText recipe_video_name,recipe_vedio_url;
    private TextView chef_reg_name;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload__recipes_video);
        getSupportActionBar().setTitle("Upload Recipe Video URL");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        chef_reg_name =(TextView) findViewById(R.id.chefregistration_video);
        recipe_vedio_url=(EditText) findViewById(R.id.recipe_video_url);
        uploadVideo =(Button) findViewById(R.id.upload_video);
        recipe_video_name =(EditText) findViewById(R.id.recipe_video_name);
        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        chef_reg_name.setText(sharedPreferences.getString(CHEF_KEY_USERNAME,""));



        uploadVideo.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.upload_video:
                uploadFile();
                break;
        }

    }




    private void uploadFile() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST,Chef_Recipes_Youtube_Video_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();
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
                Map<String,String> params = new HashMap<>();
                params.put("chef_registrations_name",chef_reg_name.getText().toString().trim());
                params.put("recipe_video_name",recipe_video_name.getText().toString().trim());
                params.put("recipe_video_url",recipe_vedio_url.getText().toString().trim());
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);

    }



}
