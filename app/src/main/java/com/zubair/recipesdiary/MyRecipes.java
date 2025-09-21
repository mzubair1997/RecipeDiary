package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;


public class MyRecipes extends AppCompatActivity implements View.OnClickListener {
    Button recipesave,recipecamera;
    EditText recipename,recipeperpration,recipecooking,recipeserves,recipeingr,recipmethod;
    ImageView recipeimg;

    private final int IMG_REQUEST = 1;
    private Bitmap bitmap;
    TextView chefregname;

    SharedPreferences sharedPreferences;

    private String SaveUrl ="https://unplumed-masks.000webhostapp.com/recipesdiary/chefrecipes.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_recipes);
        getSupportActionBar().setTitle("My Recipes");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        chefregname =(TextView) findViewById(R.id.chefregistrationname);

        recipeimg =(ImageView) findViewById(R.id.recipesimgview);
        recipename =(EditText) findViewById(R.id.recipe_name_text);
        recipeperpration=(EditText)findViewById(R.id.recipesperttext);
        recipecooking =(EditText) findViewById(R.id.recipes_coho_text);
        recipeserves =(EditText)findViewById(R.id.recipes_serves_text);
        recipeingr =(EditText)findViewById(R.id.recipe_ingr_text);
        recipmethod =(EditText)findViewById(R.id.recipe_method_text);
        recipecamera =(Button) findViewById(R.id.recipesbtncamera);
        recipesave =(Button) findViewById(R.id.recipe_save_btn);

        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        chefregname.setText(sharedPreferences.getString(CHEF_KEY_USERNAME,""));


        recipecamera.setOnClickListener(this);
        recipesave.setOnClickListener(this);




    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.recipesbtncamera:
                selectImage();
                break;
            case R.id.recipe_save_btn:
              save();
                break;

        }

    }
    private void selectImage()
    {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent,IMG_REQUEST);
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==IMG_REQUEST && resultCode == RESULT_OK && data!=null)
        {
            Uri path = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(),path);
                recipeimg.setImageBitmap(bitmap);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void save()
    {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, SaveUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String Response = jsonObject.getString("response");
                            Toast.makeText(MyRecipes.this,response,Toast.LENGTH_LONG).show();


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
                params.put("image",imageToString(bitmap));
                params.put("chef_registration_name",chefregname.getText().toString().trim());
                params.put("recipe_name",recipename.getText().toString().trim());
                params.put("preparation_time",recipeperpration.getText().toString().trim());
                params.put("cooking_time",recipecooking.getText().toString().trim());
                params.put("serves",recipeserves.getText().toString().trim());
                params.put("ingredients",recipeingr.getText().toString().trim());
                params.put("method",recipmethod.getText().toString().trim());
                return params;
            }
        };
        MySingleton.getInstance(MyRecipes.this).addToRequestQueue(stringRequest);
        Toast.makeText(MyRecipes.this,"Recipes is Uploaded",Toast.LENGTH_LONG).show();
    }
    private String imageToString(Bitmap bitmap)
    {
        ByteArrayOutputStream byteArrayOutputStream  = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG,100,byteArrayOutputStream);
        byte[] imageByted = byteArrayOutputStream.toByteArray();
        return android.util.Base64.encodeToString(imageByted, android.util.Base64.DEFAULT);
    }
}
