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

public class Chef_Login extends AppCompatActivity implements View.OnClickListener {
    EditText usernames,pass;
    Button log,regis;
    CheckBox checkBox;
    TextView chef_forgetpassword;


    SharedPreferences sharedPreferences;
    static final String PREFS_NAME ="chef_prefs";
    private static final String KEY_REMEMBER = "remember";
    public static final String CHEF_KEY_USERNAME = "username";
    public static final String CHEF_KEY_PASS = "password";
    SharedPreferences.Editor editor;

    private String URL_Login ="https://unplumed-masks.000webhostapp.com/recipesdiary/cheflogin.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__login);

        usernames =(EditText) findViewById(R.id.user);
        pass = (EditText) findViewById(R.id.pass);
        log =(Button) findViewById(R.id.login);
        chef_forgetpassword =(TextView) findViewById(R.id.chef_forgetpassword);

        regis =(Button) findViewById(R.id.regis);
        checkBox =(CheckBox) findViewById(R.id.check);

        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        editor =sharedPreferences.edit();

        if(sharedPreferences.getBoolean(KEY_REMEMBER, false))
            checkBox.setChecked(true);
        else
            checkBox.setChecked(false);
        usernames.setText(sharedPreferences.getString(CHEF_KEY_USERNAME,""));
        pass.setText(sharedPreferences.getString(CHEF_KEY_PASS,""));


        log.setOnClickListener(this);
        regis.setOnClickListener(this);
        chef_forgetpassword.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.login:
                Login();
                break;
            case R.id.regis:
                Intent i = new Intent(getApplicationContext(),Chef_Registration.class);
                startActivity(i);
                Toast.makeText(getApplicationContext(),"Register you self",Toast.LENGTH_LONG).show();
                break;
            case R.id.chef_forgetpassword:
                Intent chef_forget_password = new Intent(Chef_Login.this,Chef_Forget_Password.class);
                startActivity(chef_forget_password);
                break;
            default:
                break;
        }

    }
    private void Login() {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Chef Login...");
        progressDialog.show();
        final String user = usernames.getText().toString().trim();
        final String pwd = pass.getText().toString().trim();
        if(checkBox.isChecked()){
            editor.putString(CHEF_KEY_USERNAME, usernames.getText().toString().trim());
            editor.putString(CHEF_KEY_PASS, pass.getText().toString().trim());
            editor.putBoolean(KEY_REMEMBER, true);
            editor.apply();
        }else{
            editor.putBoolean(KEY_REMEMBER, false);
            editor.remove(CHEF_KEY_PASS);//editor.putString(CHEF_KEY_PASS,"");
            editor.remove(CHEF_KEY_USERNAME);//editor.putString(CHEF_KEY_USERNAME, "");
            editor.apply();
            Toast.makeText(getApplicationContext(), "Please fill all the field", Toast.LENGTH_LONG).show();
        }
        RequestQueue requestQueue =Volley.newRequestQueue(getApplicationContext());
        final StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_Login,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            if (response.equals("success")){
                                Intent obj = new Intent(getApplicationContext(),Chef_Account.class);
                                startActivity(obj);
                                progressDialog.dismiss();
                                finish();
                                Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(),"Error...!!!"+e,Toast.LENGTH_LONG).show();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "ERROR...." + error, Toast.LENGTH_LONG).show();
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
