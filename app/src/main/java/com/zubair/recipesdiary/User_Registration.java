package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;
import com.basgeekball.awesomevalidation.utility.RegexTemplate;

import java.util.HashMap;
import java.util.Map;

public class User_Registration extends AppCompatActivity implements View.OnClickListener {
    private static final String REGISTER_REQUEST_URL = "https://unplumed-masks.000webhostapp.com/recipesdiary/user_registion.php";

    EditText usernames, useremails, userpasswords, userphones, usercitys, usergenders;
    Button userbtnregister;

    AwesomeValidation awesomeValidation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__registion);
        getSupportActionBar().setTitle("User Registration");


        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);
        String regexPassword = "(?=.*[a-z])(?=.*[A-Z])(?=.*[\\d])(?=.*[~`!@#\\$%\\^&\\*\\(\\)\\-_\\+=\\{\\}\\[\\]\\|\\;:\"<>,./\\?]).{8,}";

        usernames = (EditText) findViewById(R.id.userregistext);
        useremails =(EditText) findViewById(R.id.useremailstext);
        userpasswords =(EditText) findViewById(R.id.userpasswordtext);
        userphones =(EditText) findViewById(R.id.userphonenumberstext);
        usergenders =(EditText) findViewById(R.id.usergenderstext);
        usercitys =(EditText) findViewById(R.id.usercitystext);
        userbtnregister =(Button) findViewById(R.id.userbtnregister);


        awesomeValidation.addValidation(User_Registration.this,R.id.userregistext,"[a-zA-Z\\s]+",R.string.name_err);
        awesomeValidation.addValidation(User_Registration.this,R.id.useremailstext,android.util.Patterns.EMAIL_ADDRESS,R.string.email_err);
       // awesomeValidation.addValidation(User_Registration.this,R.id.userpasswordtext,regexPassword,R.string.password_err);
        awesomeValidation.addValidation(User_Registration.this,R.id.userphonenumberstext,RegexTemplate.TELEPHONE,R.string.phone_err);
        awesomeValidation.addValidation(User_Registration.this,R.id.usergenderstext,"[a-zA-Z\\s]+",R.string.gender_err);
        awesomeValidation.addValidation(User_Registration.this,R.id.usercitystext,"[a-zA-Z\\s]+",R.string.city_err);
        userbtnregister.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.userbtnregister:
                user_register();

        }
    }

    private void user_register() {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Registration...");
        progressDialog.show();
        final String username = usernames.getText().toString().trim();
        final String email = useremails.getText().toString().trim();
        final String password = userpasswords.getText().toString().trim();
        final String phone = userphones.getText().toString().trim();
        final String gender = usergenders.getText().toString().trim();
        final String city = usercitys.getText().toString().trim();
        if (awesomeValidation.validate()){
            Toast.makeText(User_Registration.this,"Data Received Successfull",Toast.LENGTH_LONG).show();
        }
        else if (username.equals("") || email.equals("") || password.equals("") || phone.equals("") || gender.equals("") || city.equals("")) {
            Toast.makeText(this, "Please fill in all fields!!!", Toast.LENGTH_LONG).show();
        } else {
            StringRequest stringRequest = new StringRequest(Request.Method.POST, REGISTER_REQUEST_URL,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {

                            try {
                                if (response.equals("success")) {
                                    Intent intent = new Intent(getApplicationContext(),User_Login.class);
                                    startActivity(intent);
                                    progressDialog.dismiss();
                                    Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();

                                }

                            }catch (Exception e) {
                                e.printStackTrace();
                                Toast.makeText(getApplicationContext(),e.getMessage()+"message",Toast.LENGTH_LONG).show();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                            Toast.makeText(getApplicationContext(),error.getMessage(),Toast.LENGTH_LONG).show();

                        }
                    }){
                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String,String> params = new HashMap<>();
                    params.put("username", username);
                    params.put("email", email);
                    params.put("password", password);
                    params.put("phone", phone);
                    params.put("gender",gender);
                    params.put("city",city);
                    return params;


                }
            };
           MySingleton.getInstance(this).addToRequestQueue(stringRequest);
           /*
           Intent reg = new Intent(User_Registration.this,User_Login.class);
            startActivity(reg);

            Toast.makeText(User_Registration.this,"You are Register!!!",Toast.LENGTH_LONG).show();
            */


        }


    }

}
