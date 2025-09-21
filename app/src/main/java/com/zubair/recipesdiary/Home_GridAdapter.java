package com.zubair.recipesdiary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

 public class Home_GridAdapter extends BaseAdapter {

    private int image[];

    private String name[];

    private Context context;

    private LayoutInflater inflater;


    public Home_GridAdapter(Context context,int image[], String name[])
    {
        this.context =context;
        this.image=image;
        this.name =name;
    }


    @Override
    public int getCount() {

        return name.length;
    }

    @Override
    public Object getItem(int i) {
        return name[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View convertGroup, ViewGroup viewGroup) {
        View gridView = convertGroup;

        if (convertGroup == null){

            inflater  =(LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);
            gridView = inflater.inflate(R.layout.home_custom_layout,null);
        }
        ///Get View
        ImageView images =(ImageView) gridView.findViewById(R.id.chefimage);
        TextView names = (TextView) gridView.findViewById(R.id.chefname);
        ///Assign Data
        images.setImageResource(image[i]);
        names.setText(name[i]);

        return gridView;
    }
}
