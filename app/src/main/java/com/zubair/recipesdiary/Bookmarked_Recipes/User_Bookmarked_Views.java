package com.zubair.recipesdiary.Bookmarked_Recipes;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.bumptech.glide.Glide;
import com.zubair.recipesdiary.Chef_CURD_Recipes;
import com.zubair.recipesdiary.Chef_CURD_Recipes_view;
import com.zubair.recipesdiary.MySingleton;
import com.zubair.recipesdiary.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class User_Bookmarked_Views extends AppCompatActivity {
    private String Delete_Bookmarked_Recipe_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/bookmarked_deleted_recipe_user.php";

    int id;
    String recpname,ppt,ckt,serves,ing,method,images;
    private Menu action;

    TextView bk_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user__bookmarked__views);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        id = getIntent().getIntExtra("id",0);
        recpname =getIntent().getExtras().getString("recipe_name");
        ppt=getIntent().getExtras().getString("preparation_time");
        ckt=getIntent().getExtras().getString("cooking_time");
        serves=getIntent().getExtras().getString("serves");
        ing = getIntent().getExtras().getString("ingredients");
        method=getIntent().getExtras().getString("method");
        images = getIntent().getExtras().getString("image");


        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.user_bkmkr_recipecollaptoolbar);
        collapsingToolbarLayout.setTitleEnabled(true);


        bk_id =(TextView) findViewById(R.id.user_bookmarked_recipe_id);
        TextView recipenmae = (TextView) findViewById(R.id.user_bkmkr_recipe_textview);
        TextView preparation=(TextView) findViewById(R.id.user_bkmkr_preparation_time);
        TextView prpt =(TextView) findViewById(R.id.user_bkmkr_preparation_title);
        TextView cooktime =(TextView) findViewById(R.id.user_bkmkr_recipes_coho_textview);
        TextView cooktitle =(TextView) findViewById(R.id.user_bkmkr_recipes_coho_title);
        TextView svs = (TextView) findViewById(R.id.user_bkmkr_recipes_serves_textview);
        TextView sertit =(TextView) findViewById(R.id.user_bkmkr_recipes_serves_title);
        TextView ingr=(TextView) findViewById(R.id.user_bkmkr_recipe_ingr_textview);
        TextView ingtitle =(TextView) findViewById(R.id.user_bkmkr_recipes_serves_title);
        TextView mtd = (TextView) findViewById(R.id.user_bkmkr_recipe_method_text);
        TextView mtdtt =(TextView) findViewById(R.id.user_bkmkr_recipe_method_title);
        ImageView reciimg = (ImageView) findViewById(R.id.user_bkmkr_recipeimageView);

        bk_id.setText(String.valueOf(id));
        recipenmae.setText(recpname);

        preparation.setText(ppt);
        cooktime.setText(ckt);
        svs.setText(serves);
        ingr.setText(ing);
        mtd.setText(method);
        Glide.with(this).load(images).into(reciimg);
        getSupportActionBar().setTitle("Edit" +recpname.toString());



    }

    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.bookmarked_menu, menu);
        action = menu;
        action.findItem(R.id.bk_menu_share);
        action.findItem(R.id.bk_menu_delete);
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem item){
        switch (item.getItemId()){
            case R.id.bk_menu_share:
                Intent share = new Intent(Intent.ACTION_SEND);
                share.setData(Uri.parse("Share Recipes"));
                share.setType("text/plain");
                share.putExtra(Intent.EXTRA_TEXT,images+"\n\n\n\n"+recpname+"\n\n\n"+ppt+"\n\n\n"+ckt+"\n\n\n"+serves+"\n\n\n"+ing+"\n\n\n"+method);
                share.putExtra(Intent.EXTRA_SUBJECT,recpname);
                Intent choose =Intent.createChooser(share,"Launch");
                startActivity(choose);
                break;
            case R.id.bk_menu_delete:

                AlertDialog.Builder dialog = new AlertDialog.Builder(User_Bookmarked_Views.this);
                dialog.setMessage("Delete this Recipe?");
                dialog.setPositiveButton("Yes" ,new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        deleteData();
                    }
                });
                dialog.setNegativeButton("Cencel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

                return true;
            default:
                return super.onOptionsItemSelected(item);

        }
        return true;
    }

    private void deleteData(){
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Deleting...");
        progressDialog.show();
        final String id= bk_id.getText().toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Delete_Bookmarked_Recipe_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Intent back = new Intent(getApplicationContext(),User_Bookmarked_Recipes.class);
                            startActivity(back);
                            progressDialog.dismiss();
                            Toast.makeText(getApplicationContext(),response,Toast.LENGTH_LONG).show();


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("id",id);
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);


    }


}
