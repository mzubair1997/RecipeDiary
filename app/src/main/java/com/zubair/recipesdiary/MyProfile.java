package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.preference.PreferenceManager;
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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;


public class MyProfile extends AppCompatActivity implements View.OnClickListener {
    Button save,camerabtn;
    ImageView imgs;
    EditText chfname,chfemail,chfdob,chfskill,chfexp,chfedu;

    SharedPreferences sharedPreferences ;
    SharedPreferences.Editor editor;

    private final int IMG_REQUEST = 1;
    private  Bitmap bitmap;
    TextView regname;


    private String SaveUrl ="https://unplumed-masks.000webhostapp.com/recipesdiary/chefprofile.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);
        getSupportActionBar().setTitle("Chef Profile");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        regname =(TextView) findViewById(R.id.registrationname);


        imgs =(ImageView) findViewById(R.id.chefimg);
        chfname =(EditText) findViewById(R.id.pfchefnametext);
        chfemail =(EditText) findViewById(R.id.chefemailtext);
        chfdob =(EditText) findViewById(R.id.pfdobtext);
        chfskill =(EditText) findViewById(R.id.skilltext);
        chfexp = (EditText) findViewById(R.id.experiencetext);
        chfedu =(EditText) findViewById(R.id.eductiontext);

        save = (Button) findViewById(R.id.pfsavebtn);
        camerabtn =(Button) findViewById(R.id.btncamra);

        camerabtn.setOnClickListener(this);
        save.setOnClickListener(this);

        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        regname.setText(sharedPreferences.getString(CHEF_KEY_USERNAME,""));




    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.btncamra:
                selectImage();
                break;
            case R.id.pfsavebtn:
               save();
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
        progressDialog.setMessage("Chef Profile Uploaded...");
        progressDialog.show();
        StringRequest stringRequest = new StringRequest(Request.Method.POST, SaveUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            progressDialog.dismiss();
                            Toast.makeText(MyProfile.this,response,Toast.LENGTH_LONG).show();

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(MyProfile.this,"Error...!!!",Toast.LENGTH_LONG).show();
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
                params.put("chef_registration_name",regname.getText().toString().trim());
                params.put("chef_name",chfname.getText().toString().trim());
                params.put("email",chfemail.getText().toString().trim());
                params.put("date_of_birth",chfdob.getText().toString().trim());
                params.put("skills",chfskill.getText().toString().trim());
                params.put("experience",chfexp.getText().toString().trim());
                params.put("education",chfedu.getText().toString().trim());
                return params;
            }
        };

        MySingleton.getInstance(MyProfile.this).addToRequestQueue(stringRequest);

    }
    private String imageToString(Bitmap bitmap)
    {
        ByteArrayOutputStream byteArrayOutputStream  = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG,100,byteArrayOutputStream);
        byte[] imageByted = byteArrayOutputStream.toByteArray();
        return android.util.Base64.encodeToString(imageByted, android.util.Base64.DEFAULT);
    }
}
