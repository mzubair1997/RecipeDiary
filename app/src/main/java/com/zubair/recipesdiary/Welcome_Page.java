package com.zubair.recipesdiary;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Welcome_Page extends AppCompatActivity implements View.OnClickListener {
    Button user_sign,chef_sign;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome__page);
        user_sign = (Button) findViewById(R.id.usersign);

        chef_sign=(Button) findViewById(R.id.chefsign);


        user_sign.setOnClickListener(this);

        chef_sign.setOnClickListener(this);





    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.usersign:
                Intent usign = new Intent(Welcome_Page.this,User_Login.class);
                startActivity(usign);
                finish();
                break;

            case R.id.chefsign:
                Intent chef_login = new Intent(this,Chef_Login.class);
                startActivity(chef_login);
                finish();
                break;

                default:
                    break;
        }

    }
}
