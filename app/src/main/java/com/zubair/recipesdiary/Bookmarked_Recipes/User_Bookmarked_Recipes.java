package com.zubair.recipesdiary.Bookmarked_Recipes;

import android.app.SearchManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SearchView;
import android.view.Menu;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.zubair.recipesdiary.MySingleton;
import com.zubair.recipesdiary.R;
import com.zubair.recipesdiary.Recipes_Categories_Modul.Chinese_Recipes;
import com.zubair.recipesdiary.Recipes_Categories_Modul.Chinese_Recipes_Adapter;
import com.zubair.recipesdiary.Recpies_Categories_list;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class User_Bookmarked_Recipes extends AppCompatActivity {
    private static final String Bookmarked_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/user_bookmarked_fatchdata.php";
    List<Recpies_Categories_list> bklists;
    RecyclerView recyclerView;
    SearchView searchView;
    User_Bookmarked_Adapter adapter;
    TextView user_reg;

    SharedPreferences sharedPreferences;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__bookmarked__recipes);
        getSupportActionBar().setTitle("User Bookmarked Recipes");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        user_reg =(TextView) findViewById(R.id.user_reg_name);
        sharedPreferences =this.getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        user_reg.setText(sharedPreferences.getString(KEY_USERNAME,""));



        recyclerView = (RecyclerView) findViewById(R.id.user_bookmarked_recipes_recycler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        bklists = new ArrayList<>();
        loadChinese_Recipes();

    }

    private void loadChinese_Recipes() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Bookmarked_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                bklists.add(new Recpies_Categories_list(

                                        recipes.getInt("recipe_id"),
                                        recipes.getString("recipe_name"),
                                        recipes.getString("preparation_time"),
                                        recipes.getString("cooking_time"),
                                        recipes.getString("serves"),
                                        recipes.getString("ingredients"),
                                        recipes.getString("method"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/"+recipes.getString("image")

                                ));
                            }
                            adapter = new User_Bookmarked_Adapter(User_Bookmarked_Recipes.this,bklists);
                            recyclerView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("user_registration_name",user_reg.getText().toString().trim());
                return params;
            }

        };;
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);


    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchbar,menu);
        SearchManager searchManager= (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView =(SearchView) menu.findItem(R.id.search).getActionView();
        searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
        searchView.setMaxWidth(Integer.MAX_VALUE);
        searchView.setQueryHint(getString(R.string.search));
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                newText=newText.toLowerCase();
                List<Recpies_Categories_list> myList =new ArrayList<>();
                for (Recpies_Categories_list recpies_categories_list:bklists){
                    String recipes_name=recpies_categories_list.getRecipe_name().toLowerCase();
                    if (recipes_name.contains(newText))
                        myList.add(recpies_categories_list);
                }
                adapter.setSearchOperation(myList);

                return false;
            }
        });

        return true;
    }
}
