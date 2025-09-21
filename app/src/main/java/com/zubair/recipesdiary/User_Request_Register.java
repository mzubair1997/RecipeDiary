package com.zubair.recipesdiary;

import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.Map;

public class User_Request_Register extends StringRequest {

    private static final String REGISTER_REQUEST_URL = "https://unplumed-masks.000webhostapp.com/recipesdiary/user_registion.php";
    private Map<String, String> params;

    public User_Request_Register(String username, String email, String password, String phone, String gender,String city, Response.Listener<String> listener) {
        super(Method.POST, REGISTER_REQUEST_URL, listener, null);
        params = new HashMap<>();
        params.put("username", username);
        params.put("email", email);
        params.put("password", password);
        params.put("phone", phone);
        params.put("gender",gender);
        params.put("city",city);
    }

    @Override
    public Map<String, String> getParams() {
        return params;
    }
}
