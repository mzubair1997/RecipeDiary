package com.zubair.recipesdiary;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.app.FragmentStatePagerAdapter;

import java.util.ArrayList;

public class Chef_Recipes_PageAadpater extends FragmentPagerAdapter {

    int mNoOfTab;
    ArrayList<String> values;
    public Chef_Recipes_PageAadpater(FragmentManager fm, ArrayList<String> values)
    {
        super(fm);
        this.values = values;
       // this.mNoOfTab = NumberOfTabs;
    }

    @Override
    public Fragment getItem(int position) {
        Fragment fragment = null;
        switch (position){
            case 0:
              fragment = new Fragment_Chef_About();
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("values", values);
                fragment.setArguments(bundle);
              break;
            case 1:
                fragment = new Fragment_Chef_Recipes_List();
                break;
            case 2:
                fragment = new Fragment_Chef_Recpies_Video();
                break;
        }
        return fragment;
    }

    @Override
    public int getCount() {
        return 3;
    }
}
