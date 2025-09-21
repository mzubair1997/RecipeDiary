package com.zubair.recipesdiary.Recipes_Categories_Modul;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.zubair.recipesdiary.R;

public class Recipes_Categoires extends AppCompatActivity implements View.OnClickListener {
    Button pakrec,chmrec,gerrec,ftfdrec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipes__categoires);
        getSupportActionBar().setTitle("Recipes Categoires");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        pakrec = (Button) findViewById(R.id.pakistani_recipes);
        chmrec=(Button) findViewById(R.id.chinese_recipes);
        gerrec=(Button) findViewById(R.id.germani_recipes);
        ftfdrec=(Button) findViewById(R.id.fastfood_recipes);

        pakrec.setOnClickListener(this);
        chmrec.setOnClickListener(this);
        gerrec.setOnClickListener(this);
        ftfdrec.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.pakistani_recipes:
                Intent pk= new Intent(getApplicationContext(),Pakistani_Recipes.class);
                startActivity(pk);
                break;
            case R.id.chinese_recipes:
                Intent ch= new Intent(getApplicationContext(),Chinese_Recipes.class);
                startActivity(ch);
                break;
            case R.id.germani_recipes:
                Intent gm = new Intent(getApplicationContext(),Germani_Recipes.class);
                startActivity(gm);
                break;
            case R.id.fastfood_recipes:
                Intent ffd= new Intent(getApplicationContext(),FastFood_Recipes.class);
                startActivity(ffd);
                break;
                default:
                    break;
        }

    }
}
