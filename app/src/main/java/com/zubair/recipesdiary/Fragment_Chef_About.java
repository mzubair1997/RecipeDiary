package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static android.app.Activity.RESULT_OK;
import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class Fragment_Chef_About extends Fragment implements View.OnClickListener {
    final String User_Following_Chef_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/user_following_chef.php";
    final String User_UNFollowing_Chef_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/user_unfollowing_chef.php";
    static final String PREF_ABOUT ="chef_reg_pref";
    public static final String CHEF_KEY_REG_USERNAME ="chef_reg_name";
    SharedPreferences.Editor editor;
    Button follower,unfollowing;
    private Bitmap bitmap;


    ImageView chfimages;
    TextView chfnames,chfemail,chfdob,chfsikll,chfexp,chfedu,chef_registration_name_database,user_registration_name_database;
    SharedPreferences sharedPreferences;


    ArrayList<String> data;
    View v;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v= inflater.inflate(R.layout.fragmanet_chef_about,container,false);

        follower =(Button) v.findViewById(R.id.followingbtn);
        unfollowing =(Button) v.findViewById(R.id.unfollowingbtn);

        user_registration_name_database =(TextView) v.findViewById(R.id.user_registration_name_database);
        chef_registration_name_database =(TextView) v.findViewById(R.id.chef_registration_name_database);
        chfimages = (ImageView) v.findViewById(R.id.chefimg_about);
        chfnames = (TextView) v.findViewById(R.id.pfchefnametext_about);
        chfemail = (TextView) v.findViewById(R.id.chefemailtext);
        chfdob =(TextView) v.findViewById(R.id.chfdobtext);
        chfsikll =(TextView) v.findViewById(R.id.chfskilltext);
        chfexp =(TextView) v.findViewById(R.id.chfexperiencetext);
        chfedu =(TextView) v.findViewById(R.id.chfeductiontext);

        sharedPreferences =this.getActivity().getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        user_registration_name_database.setText(sharedPreferences.getString(KEY_USERNAME,""));

        follower.setOnClickListener(this);
        unfollowing.setOnClickListener(this);

        return v;
    }
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);


        Bundle arguments =this.getArguments();
        if(arguments!=null) {


            data = getArguments().getStringArrayList("values");
            chef_registration_name_database.setText(data.get(0));
            sharedPreferences = getActivity().getSharedPreferences("chef_reg_pref",Context.MODE_PRIVATE);
            editor = sharedPreferences.edit();
            editor.putString(CHEF_KEY_REG_USERNAME,chef_registration_name_database.getText().toString().trim());
            editor.apply();

            //set image in glide
            Glide.with(getActivity()).load(data.get(1)).into(chfimages);
            chfnames.setText(data.get(2));
            chfemail.setText(data.get(3));
            chfdob.setText(data.get(4));
            chfsikll.setText(data.get(5));
            chfexp.setText(data.get(6));
            chfedu.setText(data.get(7));
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.followingbtn:
                User_following_chef();
                break;
            case R.id.unfollowingbtn:
                User_unfollowing_chef();
        }
    }


    private void User_following_chef() {
        final String user_reg = user_registration_name_database.getText().toString().trim();
        final String chef_reg = chef_registration_name_database.getText().toString().trim();
        final String chef_name= chfnames.getText().toString().trim();
        final String chef_email =chfemail.getText().toString().trim();
        final String chef_dob = chfdob.getText().toString().trim();
        final String chef_sikll = chfsikll.getText().toString().trim();
        final String chef_exp = chfexp.getText().toString().trim();
        final String chef_edu = chfedu.getText().toString().trim();



        StringRequest stringRequest = new StringRequest(Request.Method.POST,User_Following_Chef_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Toast.makeText(getActivity(),response,Toast.LENGTH_LONG).show();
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
                params.put("image",data.get(1));
                params.put("user_registration_name",user_reg);
                params.put("chef_registration_name",chef_reg);
                params.put("chef_name",chef_name);
                params.put("chef_email",chef_email);
                params.put("chef_dob",chef_dob);
                params.put("chef_sikll",chef_sikll);
                params.put("chef_expr",chef_exp);
                params.put("chef_edu",chef_edu);
                return params;
            }
        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);
        Toast.makeText(getActivity(),"Following",Toast.LENGTH_LONG).show();
    }


    private void User_unfollowing_chef() {
        final ProgressDialog progressDialog = new ProgressDialog(getActivity());
        progressDialog.setMessage("UnFollowing...");
        progressDialog.show();
        final String user_reg = user_registration_name_database.getText().toString().trim();
        final String chef_reg = chef_registration_name_database.getText().toString().trim();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, User_UNFollowing_Chef_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Intent back = new Intent(getActivity(),Home.class);
                            startActivity(back);
                            progressDialog.dismiss();
                            Toast.makeText(getActivity(),response,Toast.LENGTH_LONG).show();


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("user_registration_name",user_reg);
                params.put("chef_registration_name",chef_reg);
                return params;
            }
        };
        MySingleton.getInstance(getActivity()).addToRequestQueue(stringRequest);


    }


    private String getStringImage(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] imageBytes = baos.toByteArray();
        String encodedImage = Base64.encodeToString(imageBytes, Base64.DEFAULT);
        return encodedImage;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri filePath = data.getData();
            try {

                bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), filePath);

                chfimages.setImageBitmap(bitmap);

            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }


}
