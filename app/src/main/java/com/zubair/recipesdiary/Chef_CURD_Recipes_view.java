package com.zubair.recipesdiary;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.opengl.Visibility;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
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


public class Chef_CURD_Recipes_view extends AppCompatActivity {
    private String Update_Recipe_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/update_recipes.php";
    private String Delete_Recipe_URL="https://unplumed-masks.000webhostapp.com/recipesdiary/delete_recipes.php";

    private Menu action;
    int id;

   private String recipe_name, preparation_time,cooking_time, serves, ingredients, method ,images;

    private Bitmap bitmap;





    private final int IMG_REQUEST = 1;

    EditText recipenmae,preparations,cooktime,svs,ingr,mtd,recipe_id_id;
    ImageView reciimg;
    FloatingActionButton mFabChoosePic;

     @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__curd__recipes_view);
         getSupportActionBar().setDisplayHomeAsUpEnabled(true);

         id = getIntent().getIntExtra("id",0);
         recipe_name =getIntent().getExtras().getString("recipe_name");
         preparation_time=getIntent().getExtras().getString("preparation_time");
         cooking_time=getIntent().getExtras().getString("cooking_time");
         serves=getIntent().getExtras().getString("serves");
         ingredients= getIntent().getExtras().getString("ingredients");
         method=getIntent().getExtras().getString("method");
         images = getIntent().getStringExtra("image");

        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.recipecollaptoolbar_crud);
        collapsingToolbarLayout.setTitleEnabled(true);
        recipe_id_id =(EditText) findViewById(R.id.curd_recipe_id);
        recipenmae = (EditText) findViewById(R.id.recipe_textview_crud);
        preparations=(EditText) findViewById(R.id.preparation_time_crud);
        TextView parptitle =(TextView) findViewById(R.id.preparation_titlr_crud);
        cooktime =(EditText) findViewById(R.id.recipes_coho_textview_crud);
        TextView cooktitlre=(TextView) findViewById(R.id.recipes_coho_title_crud);
        svs = (EditText) findViewById(R.id.recipes_serves_textview_crud);
        TextView servesttitle =(TextView) findViewById(R.id.recipes_serves_title_crud);
        ingr=(EditText) findViewById(R.id.recipe_ingr_textview_crud);
        TextView ingtitle =(TextView) findViewById(R.id.recipe_ingr_title_crud);
        mtd = (EditText) findViewById(R.id.recipe_method_text_crud);
        TextView mtdtitle =(TextView) findViewById(R.id.recipe_method_title_crud);
        reciimg = (ImageView) findViewById(R.id.recipeimageView_crud);
         mFabChoosePic = findViewById(R.id.fabChoosePic);

         mFabChoosePic.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 chooseFile();
             }
         });

         setDataFromIntentExtra();


    }

    private void setDataFromIntentExtra() {


             readMode();
             getSupportActionBar().setTitle("Edit" +recipe_name.toString());

             recipe_id_id.setText(String.valueOf(id));
             recipenmae.setText(recipe_name);
             preparations.setText(preparation_time);
             cooktime.setText(cooking_time);
             svs.setText(serves);
             ingr.setText(ingredients);
             mtd.setText(method);
             Glide.with(this).load(images)
                     .into(reciimg);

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
                 imm.showSoftInput(recipenmae,InputMethodManager.SHOW_IMPLICIT);
                 action.findItem(R.id.menu_edit).setVisible(true);
                 action.findItem(R.id.menu_delete).setVisible(true);
                 action.findItem(R.id.menu_save).setVisible(true);
                 return true;
             case R.id.menu_save:

                 if (id==0){
                     if (TextUtils.isEmpty(recipenmae.getText().toString()) ||
                             TextUtils.isEmpty(preparations.getText().toString()) ||
                             TextUtils.isEmpty(cooktime.getText().toString()) ||
                             TextUtils.isEmpty(svs.getText().toString())||
                             TextUtils.isEmpty(ingr.getText().toString())||
                             TextUtils.isEmpty(mtd.getText().toString())){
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

                 AlertDialog.Builder dialog = new AlertDialog.Builder(Chef_CURD_Recipes_view.this);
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
        final String id= recipe_id_id.getText().toString();
        final String recipe_name = recipenmae.getText().toString().trim();
        final String preparation_time = preparations.getText().toString().trim();
        final String cooking_time = cooktime.getText().toString().trim();
        final String serves = svs.getText().toString().trim();
        final String ingredients  =ingr.getText().toString().trim();
        final String method = mtd.getText().toString().trim();
         String images = null;
        if (bitmap == null) {
            images = "";
        } else {
            images = getStringImage(bitmap);
        }
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Update_Recipe_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String responsee = jsonObject.getString("response");
                            Intent refresh = new Intent(getApplicationContext(),Chef_CURD_Recipes_view.class);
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

                params.put("id",id);
                params.put("recipe_name",recipe_name);
                params.put("preparation_time",preparation_time);
                params.put("cooking_time",cooking_time);
                params.put("serves",serves);
                params.put("ingredients",ingredients);
                params.put("method",method);
                params.put("image",getStringImage(bitmap));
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
        final String id= recipe_id_id.getText().toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Delete_Recipe_URL,
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Intent back = new Intent(getApplicationContext(),Chef_CURD_Recipes.class);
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

    private void chooseFile() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent,IMG_REQUEST);
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 &&requestCode==IMG_REQUEST && resultCode == RESULT_OK && data!=null)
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

    private String getStringImage(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] imageBytes = baos.toByteArray();
        String encodedImage = Base64.encodeToString(imageBytes, Base64.DEFAULT);
        return encodedImage;
    }

    void readMode(){
        recipenmae.setFocusableInTouchMode(false);
        preparations.setFocusableInTouchMode(false);
        svs.setFocusableInTouchMode(false);
        cooktime.setFocusableInTouchMode(false);
        ingr.setFocusableInTouchMode(false);
        mtd.setFocusableInTouchMode(false);
        reciimg.setVisibility(View.INVISIBLE);


    }

    private void editMode() {
        recipenmae.setFocusableInTouchMode(true);
        preparations.setFocusableInTouchMode(true);
        svs.setFocusableInTouchMode(true);
        cooktime.setFocusableInTouchMode(true);
        ingr.setFocusableInTouchMode(true);
        mtd.setFocusableInTouchMode(true);
        reciimg.setVisibility(View.VISIBLE);
    }

}
