package com.zubair.recipesdiary;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import android.support.v7.widget.SearchView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;


public class Chef_CURD_Recipes extends AppCompatActivity {
    private static final String CRUD_Recipes_url = "https://unplumed-masks.000webhostapp.com/recipesdiary/recipes_listview_fatch_image_and_name.php";
    List<Chef_CRUD_Recipes_list> chef_crud_recipes_lists;
    RecyclerView recyclerView;
    TextView fatchregname;
    SharedPreferences sharedPreferences;
    private SearchView searchView;
    Chef_CRUD_Recipes_Adapter adapter;

    FloatingActionButton upload_recipe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__curd__recipes);
        getSupportActionBar().setTitle("CURD Recipes");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = (RecyclerView) findViewById(R.id.recylcerView_curdrecipe);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        chef_crud_recipes_lists = new ArrayList<>();

        fatchregname = (TextView) findViewById(R.id.chefregistrationfatchdata);
        sharedPreferences = this.getSharedPreferences("chef_prefs", Context.MODE_PRIVATE);
        fatchregname.setText(sharedPreferences.getString(CHEF_KEY_USERNAME, ""));


        upload_recipe = (FloatingActionButton) findViewById(R.id.recipe_fab);
        upload_recipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myrecipes = new Intent(Chef_CURD_Recipes.this, MyRecipes.class);
                startActivity(myrecipes);
            }
        });

        loadCURD_Recipes();

    }

    private void loadCURD_Recipes() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, CRUD_Recipes_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                chef_crud_recipes_lists.add(new Chef_CRUD_Recipes_list(

                                        recipes.getInt("recipe_id"),
                                        recipes.getString("recipe_name"),
                                        recipes.getString("preparation_time"),
                                        recipes.getString("cooking_time"),
                                        recipes.getString("serves"),
                                        recipes.getString("ingredients"),
                                        recipes.getString("method"),
                                        "https://unplumed-masks.000webhostapp.com/recipesdiary/" + recipes.getString("image")

                                ));
                            }
                            adapter = new Chef_CRUD_Recipes_Adapter(Chef_CURD_Recipes.this, chef_crud_recipes_lists);
                            recyclerView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }

        }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("chef_registration_name", fatchregname.getText().toString().trim());
                return params;
            }

        };

        Volley.newRequestQueue(getApplicationContext()).add(stringRequest);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchbar,menu);
        SearchManager searchManager =(SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView =(SearchView) menu.findItem(R.id.search).getActionView();
        searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
        searchView.setMaxWidth(Integer.MAX_VALUE);
        searchView.setQueryHint("Search Recipes");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                newText =newText.toLowerCase();
                List<Chef_CRUD_Recipes_list> list =new ArrayList<>();
                for(Chef_CRUD_Recipes_list chef_crud_recipes_list :chef_crud_recipes_lists){
                    String chef_recipe= chef_crud_recipes_list.getCurd_recipe_name().toLowerCase();
                    if (chef_recipe.contains(newText))
                        list.add(chef_crud_recipes_list);
                }
                adapter.setSearchOperation(list);
                return false;
            }
        });

        return true;
    }
}