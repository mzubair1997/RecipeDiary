package com.zubair.recipesdiary;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Chef_CRUD_Recipe_Video_URL_Views extends AppCompatActivity {
    private String Update_Recipe_video_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/update_recipe_video_url.php";
    private String Delete_Recipe_video_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/delete_recipe_video_url.php";

    private Menu action;




    EditText recips_video_name,recipe_video_urls,video_recipes_id;
    TextView curdrecipetextview,curdurlteztview;

    int id;
    private String recipe_video_names,recipe_videos_url;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__crud__recipe__video__url__views);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        id = getIntent().getIntExtra("recipe_video_id",0);
        recipe_video_names = getIntent().getStringExtra("recipe_video_name");
        recipe_videos_url =getIntent().getStringExtra("recipe_video_url");



        video_recipes_id =(EditText) findViewById(R.id.video_recipe_id);
        curdrecipetextview =(TextView) findViewById(R.id.curd_recipe_video_textview);
        recips_video_name =(EditText) findViewById(R.id.curd_recipe_video_name);

        curdurlteztview =(TextView) findViewById(R.id.curd_recipe_video_url_textview);
        recipe_video_urls=(EditText) findViewById(R.id.curd_recipe_video_url);


        setDataFromIntentExtra();




    }

    private void setDataFromIntentExtra() {


        readMode();
        getSupportActionBar().setTitle("Edit" +recipe_video_names.toString());
        video_recipes_id.setText(String.valueOf(id));
        recips_video_name.setText(recipe_video_names);
        recipe_video_urls.setText(recipe_videos_url);


    }


    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_editor, menu);
        action = menu;
        action.findItem(R.id.menu_save).setVisible(false);

        if (id == 0){

            action.findItem(R.id.menu_edit).setVisible(false);
            action.findItem(R.id.menu_delete).setVisible(false);
            action.findItem(R.id.menu_save).setVisible(true);

        }

        return true;
    }
    public boolean onOptionsItemSelected(MenuItem item){
        switch (item.getItemId()){
            case R.id.menu_edit:
                editMode();
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(recips_video_name,InputMethodManager.SHOW_IMPLICIT);
                action.findItem(R.id.menu_edit).setVisible(true);
                action.findItem(R.id.menu_delete).setVisible(true);
                action.findItem(R.id.menu_save).setVisible(true);
                return true;
            case R.id.menu_save:

                if (id==0){
                    if (TextUtils.isEmpty(recips_video_name.getText().toString()) ||
                            TextUtils.isEmpty(recipe_video_urls.getText().toString())){
                        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
                        alertDialog.setMessage("Please complete the field!");
                        alertDialog.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });
                        alertDialog.show();
                    }

                }else {

                    updateData();
                    action.findItem(R.id.menu_edit).setVisible(true);
                    action.findItem(R.id.menu_save).setVisible(false);
                    action.findItem(R.id.menu_delete).setVisible(true);

                    readMode();
                }
                return true;
            case R.id.menu_delete:

                AlertDialog.Builder dialog = new AlertDialog.Builder(Chef_CRUD_Recipe_Video_URL_Views.this);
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
    }

    private void updateData() {

        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Updating...");
        progressDialog.show();

        readMode();
        final String video_recipe_id= video_recipes_id.getText().toString();
        final String video_recipe_name = recips_video_name.getText().toString().trim();
        final String recipe_video_url = recipe_video_urls.getText().toString().trim();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Update_Recipe_video_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Intent refresh = new Intent(getApplicationContext(),Chef_CRUD_Recipe_Video_URL_Views.class);
                            startActivity(refresh);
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

                params.put("video_recipe_id",video_recipe_id);
                params.put("recipe_video_name",video_recipe_name);
                params.put("recipe_video_url",recipe_video_url);
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);





    }




    private void deleteData(){
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Deleting...");
        progressDialog.show();

        readMode();
        final String recipe_video_id= video_recipes_id.getText().toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Delete_Recipe_video_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Intent back = new Intent(Chef_CRUD_Recipe_Video_URL_Views.this,Chef_CRUD_Recipes_Videos.class);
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
                params.put("recipe_video_id",recipe_video_id);
                return params;
            }
        };
        MySingleton.getInstance(this).addToRequestQueue(stringRequest);


    }




    void readMode(){
        recips_video_name.setFocusableInTouchMode(false);
        recipe_video_urls.setFocusableInTouchMode(false);

    }

    private void editMode() {
        recips_video_name.setFocusableInTouchMode(true);
        recipe_video_urls.setFocusableInTouchMode(true);

    }


}
