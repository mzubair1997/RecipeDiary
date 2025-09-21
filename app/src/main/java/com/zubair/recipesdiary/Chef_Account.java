package com.zubair.recipesdiary;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;

import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_PASS;
import static com.zubair.recipesdiary.Chef_Login.CHEF_KEY_USERNAME;

public class Chef_Account extends AppCompatActivity implements View.OnClickListener {
    Button mypf,myrecipe,recipevideo,myfav,setting,logout;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__account);

        mypf =(Button) findViewById(R.id.myprofile);
        myrecipe=(Button) findViewById(R.id.myrecipes);
        recipevideo=(Button) findViewById(R.id.recipesvideos);
        myfav =(Button) findViewById(R.id.myfavorite);
        setting =(Button) findViewById(R.id.setting);
        logout =(Button) findViewById(R.id.logout);

        sharedPreferences = this.getSharedPreferences("chef_prefs",Context.MODE_PRIVATE);
        editor =sharedPreferences.edit();

        final FragmentManager fragmentManager = getSupportFragmentManager();


        mypf.setOnClickListener(this);
        myrecipe.setOnClickListener(this);
        recipevideo.setOnClickListener(this);
        myfav.setOnClickListener(this);
        setting.setOnClickListener(this);
        logout.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.myprofile:
                Intent mypf = new Intent(Chef_Account.this,MyProfile.class);
                startActivity(mypf);
                break;
            case R.id.myrecipes:
                Intent curdrecipes = new Intent(Chef_Account.this,Chef_CURD_Recipes.class);
                startActivity(curdrecipes);
                break;
            case R.id.recipesvideos:
                Intent recipevideos = new Intent(Chef_Account.this,Chef_CRUD_Recipes_Videos.class);
                startActivity(recipevideos);
                break;
            case R.id.myfavorite:
                Intent myfavrecipes= new Intent(Chef_Account.this,My_Favorite_Recipes.class);
                startActivity(myfavrecipes);
                break;
            case R.id.setting:
                Intent setting = new Intent(Chef_Account.this,Chef_Account_Setting.class);
                startActivity(setting);
                break;
            case R.id.logout:
                AlertDialog.Builder alert =new AlertDialog.Builder(Chef_Account.this);
                alert.setTitle("LOGOUT");
                alert.setMessage("Do You Went To Logout.....!!!!");
                alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Intent yes = new Intent(Chef_Account.this,Chef_Login.class);
                        startActivity(yes);
                        finish();
                        editor.remove(CHEF_KEY_PASS);//editor.putString(CHEF_KEY_PASS,"");
                        editor.remove(CHEF_KEY_USERNAME);//editor.putString(CHEF_KEY_USERNAME, "");
                        editor.apply();

                    }
                });
                alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Intent no = new Intent(Chef_Account.this,Chef_Account.class);
                        startActivity(no);
                    }
                });
                alert.show();
                default:
                    break;

        }

    }
}
