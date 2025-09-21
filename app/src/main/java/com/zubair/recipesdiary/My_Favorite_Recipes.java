package com.zubair.recipesdiary;

import android.app.SearchManager;
import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.Menu;
import android.widget.SearchView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class My_Favorite_Recipes extends AppCompatActivity {
    private static final String Fav_Recipes_URl="https://unplumed-masks.000webhostapp.com/recipesdiary/recipes_listview_fatch_image_and_name.php";
    List<Recpies_Categories_list> lists;
    RecyclerView recyclerView;
    SearchView searchView;
    Favorite_Recipes_Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my__favorite__recipes);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = (RecyclerView) findViewById(R.id.fav_recylcerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        lists = new ArrayList<>();
        loadFav_Recipes();

    }

    private void loadFav_Recipes() {

        StringRequest stringRequest = new StringRequest(Request.Method.GET, Fav_Recipes_URl, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONArray array = new JSONArray(response);
                    for (int i = 0; i < array.length(); i++) {
                        JSONObject recipes = array.getJSONObject(i);
                        lists.add(new Recpies_Categories_list(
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
                    adapter = new Favorite_Recipes_Adapter(My_Favorite_Recipes.this, lists);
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
  /*
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchbar,menu);
        SearchManager searchManager =(SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView = (SearchView) menu.findItem(R.id.search).getActionView();
        searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
        searchView.setMaxWidth(Integer.MAX_VALUE);
        searchView.setQueryHint("Search Favorite Recipes");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                newText = newText.toLowerCase();
                List<Recpies_Categories_list> myList = new ArrayList<>();
                for(Recpies_Categories_list recpies_categories_list :lists){
                    String recipes_name =recpies_categories_list.getRecipe_name().toLowerCase();
                    if (recipes_name.contains(newText)){
                        myList.add(recpies_categories_list);
                    }
                    adapter.setfavSearchOperation(myList);
                }
             return false;
            }
        });
        return true;
    }
    */

}
