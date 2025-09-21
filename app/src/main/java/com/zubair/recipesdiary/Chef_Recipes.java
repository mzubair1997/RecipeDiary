package com.zubair.recipesdiary;

import android.app.SearchManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.SearchView;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class Chef_Recipes extends AppCompatActivity implements View.OnClickListener {
    TextView abouts,recipes,videos;
    ViewPager viewPager;
    Chef_Recipes_PageAadpater chef_recipes_pageAadpater;
    SearchView searchView;
    List<Recipes_list> lists;
    Recipes_listview_adapter adapter;
    SharedPreferences sharedPreferences;
    static final String CHEF_PREF_NAME ="pref";
    public static final String CHEF_USERNAME = "chefs";

    TextView textView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__recipes);
        getSupportActionBar().setTitle("Recipes");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        abouts =(TextView) findViewById(R.id.about);
        recipes =(TextView) findViewById(R.id.recpies);
        videos =(TextView) findViewById(R.id.video);
        viewPager =(ViewPager)findViewById(R.id.fragment_container);

        String chefRegistrationName = getIntent().getStringExtra("chef_registration_name");
        String img = getIntent().getStringExtra("image");
        String chefnames = getIntent().getStringExtra("chef_name");
        String chef_email = getIntent().getStringExtra("email");
        String chef_dob = getIntent().getStringExtra("date_of_birth");
        String chef_skills= getIntent().getStringExtra("skills");
        String chef_experience = getIntent().getStringExtra("experience");
        String chef_eduction =getIntent().getStringExtra("education");



        ArrayList<String> values = new ArrayList<>();
        values.add(chefRegistrationName);
        values.add(img);
        values.add(chefnames);
        values.add(chef_email);
        values.add(chef_dob);
        values.add(chef_skills);
        values.add(chef_experience);
        values.add(chef_eduction);

        chef_recipes_pageAadpater = new Chef_Recipes_PageAadpater(getSupportFragmentManager(),values);
        viewPager.setAdapter(chef_recipes_pageAadpater);








        abouts.setOnClickListener(this);
        recipes.setOnClickListener(this);
        videos.setOnClickListener(this);



        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {

            }

            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onPageSelected(int position) {
                onChangeTab(position);
            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });
    }
    @RequiresApi(api = Build.VERSION_CODES.M)
    private void onChangeTab(int position) {
        if (position ==0)
        {
            abouts.setTextSize(25);
            abouts.setTextColor(getColor(R.color.colorAccent));

            recipes.setTextColor(25);
            recipes.setTextColor(getColor(R.color.colorPrimary));

            videos.setTextColor(25);
            videos.setTextColor(getColor(R.color.colorPrimary));

        }
        if (position ==1)
        {
            abouts.setTextSize(25);
            abouts.setTextColor(getColor(R.color.colorPrimary));

            recipes.setTextColor(25);
            recipes.setTextColor(getColor(R.color.colorAccent));

            videos.setTextColor(20);
            videos.setTextColor(getColor(R.color.colorPrimary));

        }
        if (position ==2)
        {
            abouts.setTextSize(25);
            abouts.setTextColor(getColor(R.color.colorPrimary));

            recipes.setTextColor(25);
            recipes.setTextColor(getColor(R.color.colorPrimary));

            videos.setTextColor(25);
            videos.setTextColor(getColor(R.color.colorAccent));

        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.about:
                viewPager.setCurrentItem(0);
                break;
            case R.id.recpies:
                viewPager.setCurrentItem(1);
                break;
            case R.id.video:
                viewPager.setCurrentItem(2);
                break;

        }

    }

    @Override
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
                List<Recipes_list> myList =new ArrayList<>();
                for (Recipes_list recipes_list:lists){
                    String recipes_name=recipes_list.getRecipe_name().toLowerCase();
                    if (recipes_name.contains(newText))
                        myList.add(recipes_list);
                }
                adapter.setSearchOperation(myList);

                return false;
            }
        });
        return true;
    }
}
