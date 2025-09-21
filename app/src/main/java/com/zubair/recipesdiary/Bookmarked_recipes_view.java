package com.zubair.recipesdiary;

import android.support.design.widget.CollapsingToolbarLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toolbar;

import com.bumptech.glide.Glide;

public class Bookmarked_recipes_view extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmarked_recipes_view);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        String recpname =getIntent().getExtras().getString("recipe_name");
        String ppt=getIntent().getExtras().getString("preparation_time");
        String ckt=getIntent().getExtras().getString("cooking_time");
        String serves=getIntent().getExtras().getString("serves");
        String  ing = getIntent().getExtras().getString("ingredients");
        String method=getIntent().getExtras().getString("method");
        String images = getIntent().getExtras().getString("image");


        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.recipecollaptoolbar_bkmkr);
        collapsingToolbarLayout.setTitleEnabled(true);

        TextView recipenmae = (TextView) findViewById(R.id.recipe_textview_bkmkr);
        TextView preparation=(TextView) findViewById(R.id.preparation_time_bkmkr);
        TextView prpt =(TextView) findViewById(R.id.preparation_title_bkmkr);
        TextView cooktime =(TextView) findViewById(R.id.recipes_coho_textview_bkmkr);
        TextView cooktitle =(TextView) findViewById(R.id.recipes_coho_title_bkmkr);
        TextView svs = (TextView) findViewById(R.id.recipes_serves_textview_bkmkr);
        TextView sertit =(TextView) findViewById(R.id.recipes_serves_title_bkmkr);
        TextView ingr=(TextView) findViewById(R.id.recipe_ingr_textview_bkmkr);
        TextView ingtitle =(TextView) findViewById(R.id.recipes_serves_title_bkmkr);
        TextView mtd = (TextView) findViewById(R.id.recipe_method_text_bkmkr);
        TextView mtdtt =(TextView) findViewById(R.id.recipe_method_title_bkmkr);
        ImageView reciimg = (ImageView) findViewById(R.id.recipeimageView_bkmkr);

        recipenmae.setText(recpname);

        preparation.setText(ppt);
        cooktime.setText(ckt);
        svs.setText(serves);
        ingr.setText(ing);
        mtd.setText(method);
        Glide.with(this).load(images).into(reciimg);
    }
}
