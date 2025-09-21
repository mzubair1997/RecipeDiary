package com.zubair.recipesdiary;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.util.Locale;

public class Chef_Account_Setting extends AppCompatActivity implements View.OnClickListener {
    Button setting_lag,abouts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef__account__setting);
        getSupportActionBar().setTitle("Setting");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setting_lag =(Button) findViewById(R.id.languge_setting);
        setting_lag.setOnClickListener(this);

        abouts =(Button) findViewById(R.id.about_us);
        abouts.setOnClickListener(this);



    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.languge_setting:
                showChangeLanguageDialog();
                break;
            case R.id.about_us:
                Intent about = new Intent(Chef_Account_Setting.this,About.class);
                startActivity(about);
                default:
                    break;

        }

    }
    public void showChangeLanguageDialog(){
        final String [] listItem = {"English","اردو","中文"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose Language.....");
        builder.setSingleChoiceItems(listItem, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0){
                    setLocale("en");
                    recreate();
                }
                if (which==1){
                    setLocale("ur");
                    recreate();
                }
                if (which==2){
                    setLocale("zh");
                    recreate();
                }
                //dismiss alert dialog when language selected
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        //show alert dialog
        builder.show();
    }

    private void setLocale(String lang) {
        Locale locale =new Locale(lang);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale=locale;
        getBaseContext().getResources().updateConfiguration(config,getBaseContext().getResources().getDisplayMetrics());
        //save data to share prefernece
        SharedPreferences.Editor editor = getSharedPreferences("Settings",MODE_PRIVATE).edit();
        editor.putString("My_Lang",lang);
        editor.apply();
    }
    /// Load language saved in shareperefernces
    public void loadLocale(){
        SharedPreferences preferences = getSharedPreferences("Settings",Activity.MODE_PRIVATE);
        String language = preferences.getString("My_Lang","");
        setLocale(language);
    }



}
