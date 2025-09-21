
package com.zubair.recipesdiary;

import android.app.ProgressDialog;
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

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Chef_Forget_Password extends AppCompatActivity implements View.OnClickListener {
    private String forget_Passwod_URL ="https://unplumed-masks.000webhostapp.com/recipesdiary/chef_forget_password.php";

    EditText fg_chefname,fg_phone;
    Button fg_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__forget__password);

        fg_chefname =(EditText) findViewById(R.id.fp_cheftext);
        fg_phone =(EditText) findViewById(R.id.fp_chefphonenumberstext);
        fg_btn =(Button) findViewById(R.id.chefbtnforget);
        fg_btn.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.chefbtnforget:
                forget_password();
                break;
        }
    }

    private void forget_password() {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Forget Password...");
        progressDialog.show();
        StringRequest forgetpassword = new StringRequest(Request.Method.POST, forget_Passwod_URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String response1 = jsonObject.getString("Success");
                    progressDialog.dismiss();
                    Toast.makeText(getApplicationContext(),response1+"Email Successful send Please check you mail inbox",Toast.LENGTH_LONG).show();

                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(Chef_Forget_Password.this,"Please Check Connection",Toast.LENGTH_LONG).show();


            }
        }){
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("chefname",fg_chefname.getText().toString().trim());
                params.put("phone",fg_phone.getText().toString().trim());

                return params;
            }
        };
        MySingleton.getInstance(Chef_Forget_Password.this).addToRequestQueue(forgetpassword);

    }
}
