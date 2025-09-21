package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Base64;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.bumptech.glide.Glide;
import com.jackandphantom.androidlikebutton.AndroidLikeButton;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class Recipes_view extends AppCompatActivity implements View.OnClickListener {
    final String Bookedmarked_recipes_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/bookmarked_recipe.php";
    final String love_URL ="https://unplumed-masks.000webhostapp.com/recipesdiary/recipe_love.php";
    String recpname, ppt,ckt, serves, ing,method,images;


    private List<Recipes_list> recipes_lists;

   private int id;

   Recipes_listview_adapter adapter;

  /// Recipes_listview_adapter.RecyclerViewClickListener listener;

    ImageView likerecipes, reciimg;
    private Bitmap bitmap;

    TextView recipenmae, preparation,cooktime, svs,ingr, mtd,userregname,recipe_id;
    SharedPreferences sharedPreferences;

    private Menu action;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipes_view);
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        id = getIntent().getIntExtra("id",0);
        recpname =getIntent().getExtras().getString("recipe_name");
         ppt=getIntent().getExtras().getString("preparation_time");
         ckt=getIntent().getExtras().getString("cooking_time");
         serves=getIntent().getExtras().getString("serves");
         ing = getIntent().getExtras().getString("ingredients");
        method=getIntent().getExtras().getString("method");
        images = getIntent().getExtras().getString("image");


        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.recipecollaptoolbar_id);
        collapsingToolbarLayout.setTitleEnabled(true);
        recipe_id = (TextView) findViewById(R.id.recipe_id);
        recipenmae = (TextView) findViewById(R.id.recipe_textview_ls);
         preparation=(TextView) findViewById(R.id.recipes_ppt_ls);
        TextView ptt=(TextView) findViewById(R.id.pttitle);
       cooktime =(TextView) findViewById(R.id.recipes_coho_textview);
        TextView cookt =(TextView) findViewById(R.id.cooking_title);
        svs = (TextView) findViewById(R.id.recipes_serves_textview);
        TextView svt =(TextView) findViewById(R.id.serves_title);
       ingr=(TextView) findViewById(R.id.recipe_ingr_textview);
        TextView ingtit = (TextView) findViewById(R.id.ingredient_title);
         mtd = (TextView) findViewById(R.id.recipe_method_text);
        TextView mdt = (TextView) findViewById(R.id.method_title);
        likerecipes = (ImageView) findViewById(R.id.bookmarked);


        reciimg = (ImageView) findViewById(R.id.recipeimageView_ls);

        userregname =(TextView) findViewById(R.id.userregis_name);
        sharedPreferences =this.getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        userregname.setText(sharedPreferences.getString(KEY_USERNAME,""));


        recipe_id.setText(String.valueOf(id));
        recipenmae.setText(recpname);
        preparation.setText(ppt);
        cooktime.setText(ckt);
        svs.setText(serves);
        ingr.setText(ing);
        mtd.setText(method);
        Glide.with(this).load(images).into(reciimg);

        likerecipes.setOnClickListener(this);




    }



    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.bookmarked:
                save();
                break;
        }
    }

    private void save()
    {
        final String recp = recipenmae.getText().toString().trim();
        final String ppr = preparation.getText().toString().trim();
        final String cckt= cooktime.getText().toString().trim();
        final String ser =svs.getText().toString().trim();
        final String inger = ingr.getText().toString().trim();
        final String methd = mtd.getText().toString().trim();
        final String user_reg_name = userregname.getText().toString().trim();
        StringRequest stringRequest = new StringRequest(Request.Method.POST,Bookedmarked_recipes_URL ,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
               params.put("image",reciimg.toString());
               params.put("user_registration_name",user_reg_name);
                params.put("recipe_name",recp);
                params.put("preparation_time",ppr);
                params.put("cooking_time",cckt);
                params.put("serves",ser);
                params.put("ingredients",inger);
                params.put("method",methd);
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);
        Toast.makeText(this,"Bookmarked Recipes",Toast.LENGTH_LONG).show();
    }
    private String getStringImage(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] imageBytes = baos.toByteArray();
        String encodedImage = Base64.encodeToString(imageBytes, Base64.DEFAULT);
        return encodedImage;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data!=null)
        {
            Uri path = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(),path);
                reciimg.setImageBitmap(bitmap);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.share_menu, menu);
        action = menu;
        action.findItem(R.id.menu_share);
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem item){
        switch (item.getItemId()){
            case R.id.menu_share:
                Intent share = new Intent(Intent.ACTION_SEND);
                share.setData(Uri.parse("Share Recipes"));
                share.setType("text/plain");
                share.putExtra(Intent.EXTRA_TEXT,images+"\n\n\n\n"+recpname+"\n\n\n"+ppt+"\n\n\n"+ckt+"\n\n\n"+serves+"\n\n\n"+ing+"\n\n\n"+method);
                share.putExtra(Intent.EXTRA_SUBJECT,recpname);
                Intent choose =Intent.createChooser(share,"Launch");
                startActivity(choose);
                break;

        }


        return true;
    }


    private void updateLove(int id,Boolean love) {
        final String id1 = String.valueOf(id);
        final String love_Rp =Boolean.toString(love);

        StringRequest stringRequest = new StringRequest(Request.Method.POST,love_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("id",id1);
                params.put("love",love_Rp);
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);


    }






}
