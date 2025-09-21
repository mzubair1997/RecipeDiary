package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;
import com.basgeekball.awesomevalidation.utility.RegexTemplate;

import org.json.JSONException;
import org.json.JSONObject;

public class Chef_Registration extends AppCompatActivity implements View.OnClickListener {

    EditText names, emails, passwords, phones, citys, genders;
    Button btnregister;
    AwesomeValidation awesomeValidation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__registration);

        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);
        String regexPassword = "(?=.*[a-z])(?=.*[A-Z])(?=.*[\\d])(?=.*[~`!@#\\$%\\^&\\*\\(\\)\\-_\\+=\\{\\}\\[\\]\\|\\;:\"<>,./\\?]).{8,}";



        names = (EditText) findViewById(R.id.userregis);
        emails = (EditText) findViewById(R.id.emails);
        passwords = (EditText) findViewById(R.id.passwords);
        phones = (EditText) findViewById(R.id.phonenumbers);
        genders = (EditText) findViewById(R.id.genders);
        citys = (EditText) findViewById(R.id.citys);
        btnregister = (Button) findViewById(R.id.btnregister);

        awesomeValidation.addValidation(this,R.id.userregis,"[a-zA-Z\\s]+",R.string.name_err);
        awesomeValidation.addValidation(this,R.id.emails,android.util.Patterns.EMAIL_ADDRESS,R.string.email_err);
        awesomeValidation.addValidation(this,R.id.passwords,regexPassword,R.string.password_err);
        awesomeValidation.addValidation(this,R.id.phonenumbers,RegexTemplate.TELEPHONE,R.string.phone_err);
        awesomeValidation.addValidation(this,R.id.genders,"[a-zA-Z\\s]+",R.string.gender_err);
        awesomeValidation.addValidation(this,R.id.citys,"[a-zA-Z\\s]+",R.string.city_err);

        btnregister.setOnClickListener(this);
    }

    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnregister:
                final ProgressDialog progressDialog = new ProgressDialog(this);
                progressDialog.setMessage("Registration...");
                progressDialog.show();
                final String username = names.getText().toString();
                final String email = emails.getText().toString();
                final String password = passwords.getText().toString();
                final String phone = phones.getText().toString();
                final String gender = genders.getText().toString();
                final String city = citys.getText().toString();


                if (awesomeValidation.validate()){
                    Toast.makeText(Chef_Registration.this,"Data Received Successfull",Toast.LENGTH_LONG).show();
                }
                else if (username.equals("") || email.equals("") || password.equals("") || phone.equals("") || gender.equals("") || city.equals("")) {
                    Toast.makeText(Chef_Registration.this, "Please fill in all fields!!!", Toast.LENGTH_LONG).show();
                } else {
                    Response.Listener<String> responseListener = new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
                                JSONObject jsonObject = new JSONObject(response);
                                boolean success = jsonObject.getBoolean("response");
                                if (success) {
                                    Intent intent1 = new Intent(Chef_Registration.this,Chef_Login.class);
                                    startActivity(intent1);
                                    progressDialog.dismiss();
                                   Toast.makeText(Chef_Registration.this,"save"+jsonObject,Toast.LENGTH_LONG).show();

                                } else {
                                    Toast.makeText(Chef_Registration.this,"Register Failed ",Toast.LENGTH_LONG).show();
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                                //Toast.makeText(Chef_Registration.this,"Error"+e,Toast.LENGTH_LONG).show();
                            }

                        }
                    };

                    RegisterRequest registerRequest = new RegisterRequest(username,email,password,phone,gender,city,responseListener);
                    RequestQueue queue = Volley.newRequestQueue(this);
                    queue.add(registerRequest);

                }
                break;

        }


    }
}
