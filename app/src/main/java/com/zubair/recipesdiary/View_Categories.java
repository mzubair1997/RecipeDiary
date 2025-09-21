package com.zubair.recipesdiary;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.view.View;

import com.zubair.recipesdiary.Recipes_Categories_Modul.Recipes_Categoires;

public class View_Categories extends AppCompatActivity implements View.OnClickListener {
    CardView sigle,multi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view__categories);
        getSupportActionBar().setTitle("View Categories");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        sigle =(CardView) findViewById(R.id.single_recipe);
        multi = (CardView) findViewById(R.id.multi_recipes);

        sigle.setOnClickListener(this);
        multi.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.single_recipe:
                Intent sing= new Intent(View_Categories.this,SingleCategoiresRecipes.class);
                startActivity(sing);

                break;
            case R.id.multi_recipes:
                Intent mult= new Intent(View_Categories.this,Recipes_Categoires.class);
                startActivity(mult);

                break;
                default:
                    break;

        }

    }
}
