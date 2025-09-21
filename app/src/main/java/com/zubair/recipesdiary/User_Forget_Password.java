package com.zubair.recipesdiary;

import android.app.DownloadManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class User_Forget_Password extends AppCompatActivity implements View.OnClickListener {
    private String forget_Passwod_URL ="https://unplumed-masks.000webhostapp.com/recipesdiary/user_forget_password.php";

    EditText fg_username,fg_phone;
    Button fg_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__forget__password);

        fg_username =(EditText) findViewById(R.id.fp_usertext);
        fg_phone =(EditText) findViewById(R.id.fp_userphonenumberstext);

        fg_btn =(Button) findViewById(R.id.userbtnforget);
      fg_btn.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.userbtnforget:
                forget_password();
                break;
        }
    }

    private void forget_password() {
        StringRequest forgetpassword = new StringRequest(Request.Method.POST, forget_Passwod_URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String response1 = jsonObject.getString("Success");
                    Toast.makeText(getApplicationContext(),response1+"Email Successful send Please check you mail inbox",Toast.LENGTH_LONG).show();

                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(User_Forget_Password.this,"Please Check Connection",Toast.LENGTH_LONG).show();


            }
        }){
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("username",fg_username.getText().toString().trim());
                params.put("phone",fg_phone.getText().toString().trim());

                return params;
            }
        };
        MySingleton.getInstance(User_Forget_Password.this).addToRequestQueue(forgetpassword);

    }
}
