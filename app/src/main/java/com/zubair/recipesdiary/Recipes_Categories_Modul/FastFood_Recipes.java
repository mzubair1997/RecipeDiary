package com.zubair.recipesdiary.Recipes_Categories_Modul;

import android.app.SearchManager;
import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SearchView;
import android.view.Menu;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.zubair.recipesdiary.R;
import com.zubair.recipesdiary.Recpies_Categories_list;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FastFood_Recipes extends AppCompatActivity {
    private static final String Chinese_Recipes_url="https://unplumed-masks.000webhostapp.com/recipesdiary/fastfood_recipes.php";
    List<Recpies_Categories_list> FTFDlists;
    RecyclerView recyclerView;
    SearchView searchView;
    FastFood_Recipes_Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fast_food__recipes);
        getSupportActionBar().setTitle("Fast Food Recipes");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = (RecyclerView) findViewById(R.id.fastfood_recipes_recycler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FTFDlists = new ArrayList<>();
        loadFastFood_Recipes();

    }

    private void loadFastFood_Recipes() {
        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.GET, Chinese_Recipes_url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray array = new JSONArray(response);
                            for (int i = 0; i < array.length(); i++) {
                                JSONObject recipes = array.getJSONObject(i);
                                FTFDlists.add(new Recpies_Categories_list(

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
                            adapter = new FastFood_Recipes_Adapter(FastFood_Recipes.this,FTFDlists);
                            recyclerView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        Volley.newRequestQueue(this).add(stringRequest);

    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchbar,menu);
        SearchManager searchManager= (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView =(SearchView)menu.findItem(R.id.search).getActionView();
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
                for (Recpies_Categories_list recpies_categories_list:FTFDlists){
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
