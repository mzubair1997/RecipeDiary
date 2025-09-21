package com.zubair.recipesdiary;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class User_Login extends AppCompatActivity implements View.OnClickListener{
    EditText usernames,password;
    Button login,registion;
    CheckBox checkBox;
    Boolean savelogin;
    TextView forgetpassword;
    SharedPreferences sharedPreferences;
    static final String PREFS_NAME ="prefsfile";
    public static final String KEY_REMEMBER = "remember";
    public static final String KEY_USERNAME = "username";
    public static final String KEY_PASS = "password";
    SharedPreferences.Editor editor;
    ProgressBar progressBar;


    private String URL_Login ="https://unplumed-masks.000webhostapp.com/recipesdiary/user_login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__login);
        getSupportActionBar().setTitle("User Login");

        progressBar =(ProgressBar) findViewById(R.id.loading);
        usernames = (EditText) findViewById(R.id.usertext);
        password = (EditText) findViewById(R.id.passtext);
        checkBox = (CheckBox) findViewById(R.id.usercheckbox);
        forgetpassword =(TextView) findViewById(R.id.forgetpassword);

        login = (Button) findViewById(R.id.loginbtn);
        registion =(Button) findViewById(R.id.regisbtn);

        forgetpassword.setOnClickListener(this);
        login.setOnClickListener(this);
        registion.setOnClickListener(this);

        sharedPreferences = getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();


        if(sharedPreferences.getBoolean(KEY_REMEMBER, false))
            checkBox.setChecked(true);
        else
            checkBox.setChecked(false);
        usernames.setText(sharedPreferences.getString(KEY_USERNAME,""));
        password.setText(sharedPreferences.getString(KEY_PASS,""));


    }


    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.loginbtn:
               Login();
                break;
            case R.id.regisbtn:
                Intent registions = new Intent(User_Login.this,User_Registration.class);
                startActivity(registions);
                break;
            case R.id.forgetpassword:
                Intent forget_password = new Intent(User_Login.this,User_Forget_Password.class);
                startActivity(forget_password);
                break;
        }

    }

    private void Login() {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("User Login...");
        progressDialog.show();
        final String user = usernames.getText().toString().trim();
        final String pwd = password.getText().toString().trim();
        if(checkBox.isChecked()){
            editor.putString(KEY_USERNAME, usernames.getText().toString().trim());
            editor.putString(KEY_PASS, password.getText().toString().trim());
            editor.putBoolean(KEY_REMEMBER, true);
            editor.apply();
        }else{
            editor.putBoolean(KEY_REMEMBER, false);
            editor.remove(KEY_PASS);//editor.putString(KEY_PASS,"");
            editor.remove(KEY_USERNAME);//editor.putString(KEY_USERNAME, "");
            editor.apply();

            Toast.makeText(User_Login.this, "Please fill all the field", Toast.LENGTH_LONG).show();
        }
        RequestQueue requestQueue =Volley.newRequestQueue(User_Login.this);
        final StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_Login,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            if (response.equals("success")){
                                Intent obj=new Intent(User_Login.this,Home.class);
                                startActivity(obj);
                                progressDialog.dismiss();
                                finish();
                                Toast.makeText(User_Login.this,response,Toast.LENGTH_LONG).show();
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                            Toast.makeText(User_Login.this,"Error...!!!",Toast.LENGTH_LONG).show();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(User_Login.this, "ERROR...." + error, Toast.LENGTH_LONG).show();
            }

            }
            ){
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<String, String>();
                params.put("username",user);
                params.put("password",pwd);
                return params;
            }
        };
        requestQueue.add(stringRequest);


    }



}
