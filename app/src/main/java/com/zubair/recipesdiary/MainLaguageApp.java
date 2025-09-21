package com.zubair.recipesdiary;

import android.app.Application;
import android.content.Context;

import com.zubair.recipesdiary.Helper.LocalHelper;

public class MainLaguageApp extends Application {

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocalHelper.onAttach(base,"en"));
    }
}
