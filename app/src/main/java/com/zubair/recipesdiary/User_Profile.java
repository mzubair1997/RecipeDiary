package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class User_Profile extends AppCompatActivity implements View.OnClickListener {
    Button saves,camerabtn;
    ImageView imgs;
    EditText usrname,usremail,usrdob,usrhabits,usredu;

    String images ="images";

    static final String user_pref="user";

    SharedPreferences sharedPreferences ;
    SharedPreferences.Editor editor;



    private final int IMG_REQUEST = 1;
    private Bitmap bitmap;
    TextView regnames;

    private String SaveUrl ="https://unplumed-masks.000webhostapp.com/recipesdiary/user_profile_upload.php";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__profile);
        getSupportActionBar().setTitle("User Profile");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        regnames =(TextView) findViewById(R.id.user_registrationnames);

        imgs =(ImageView) findViewById(R.id.userimg);
        usrname =(EditText) findViewById(R.id.user_pfnametext);
        usremail =(EditText) findViewById(R.id.user_emailtext);
        usrdob =(EditText) findViewById(R.id.user_pfdobtext);
        usrhabits =(EditText) findViewById(R.id.habits);
        usredu =(EditText) findViewById(R.id.user_eduction);

        camerabtn =(Button) findViewById(R.id.btnusercamra);
        saves =(Button) findViewById(R.id.user_pfsavebtn);

        camerabtn.setOnClickListener(this);
        saves.setOnClickListener(this);




        sharedPreferences = this.getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        regnames.setText(sharedPreferences.getString(KEY_USERNAME,""));

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.btnusercamra:
                selectImage();
                break;
            case R.id.user_pfsavebtn:
                save();
                break;
                default:
                    break;
        }

    }
    private void selectImage()
    {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent,IMG_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==IMG_REQUEST && resultCode == RESULT_OK && data!=null)
        {
            Uri path = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(),path);
                imgs.setImageBitmap(bitmap);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    private void save()
    {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("User Profile Uploaded...");
        progressDialog.show();
        StringRequest stringRequest = new StringRequest(Request.Method.POST, SaveUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            if (response.equals("response")){
                                Intent obj=new Intent(User_Profile.this,Home.class);
                                startActivity(obj);
                                progressDialog.dismiss();
                                finish();
                                Toast.makeText(User_Profile.this,response,Toast.LENGTH_LONG).show();
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(),"Error...!!!",Toast.LENGTH_LONG).show();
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
                params.put("image",imageToString(bitmap));
                params.put("user_registration_name",regnames.getText().toString().trim());
                params.put("user_name",usrname.getText().toString().trim());
                params.put("email",usremail.getText().toString().trim());
                params.put("date_of_birth",usrdob.getText().toString().trim());
                params.put("habits",usrhabits.getText().toString().trim());
                params.put("education",usredu.getText().toString().trim());
                return params;
            }
        };

        MySingleton.getInstance(User_Profile.this).addToRequestQueue(stringRequest);

    }
    private String imageToString(Bitmap bitmap)
    {
        ByteArrayOutputStream byteArrayOutputStream  = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG,100,byteArrayOutputStream);
        byte[] imageByted = byteArrayOutputStream.toByteArray();
        return android.util.Base64.encodeToString(imageByted, android.util.Base64.DEFAULT);
    }
}
