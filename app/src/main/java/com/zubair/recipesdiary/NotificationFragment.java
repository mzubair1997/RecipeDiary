package com.zubair.recipesdiary;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.JsonArray;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.http.GET;

public class NotificationFragment extends Fragment {
    private static final String Recipes_url="https://unplumed-masks.000webhostapp.com/recipesdiary/user_notification.php";
    List<Notification_list> notification_lists;
    RecyclerView recyclerView;
    View v;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v =inflater.inflate(R.layout.notificationfargment,container,false);
        recyclerView = v.findViewById(R.id.notif_recylcerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
         notification_lists =new ArrayList<>();

         recipenotifiaction();
        return v;

    }

    private void recipenotifiaction() {
        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.GET, Recipes_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                notification_lists.add(new Notification_list(
                                        recipes.getInt("recipe_id"),
                                        recipes.getString("recipe_name"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/" + recipes.getString("image")
                                ));
                            }
                            Notification_Adapter notification_adapter = new Notification_Adapter(getActivity(), notification_lists);
                            recyclerView.setAdapter(notification_adapter);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        Volley.newRequestQueue(getActivity()).add(stringRequest);
    }
}
