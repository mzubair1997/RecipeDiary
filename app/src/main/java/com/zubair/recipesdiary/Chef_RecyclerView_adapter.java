package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class Chef_RecyclerView_adapter extends RecyclerView.Adapter<Chef_RecyclerView_adapter.ViewHolder> {

    private Context mctx;
    private List<Chef_list> chef_lists;
    FragmentManager manager ;





    public Chef_RecyclerView_adapter(Context mctx, List<Chef_list> chef_lists){
        this.mctx = mctx;
        this.chef_lists =chef_lists;


    }
    @NonNull
    @Override

    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, final int viewType) {
        View view =LayoutInflater.from(parent.getContext()).inflate(R.layout.home_custom_layout,parent,false);
        final ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Chef_list chef_list = chef_lists.get(position);
        Glide.with(mctx)
                .load(chef_list.getImage())
                .into(holder.chefimg);
        holder.chefname.setText(chef_list.getChef_name());


        holder.chefcd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(mctx,Chef_Recipes.class);
                i.putExtra("chef_registration_name",chef_list.getChef_registration_name());
                i.putExtra("image",chef_list.getImage());
                i.putExtra("chef_name",chef_list.getChef_name());
                i.putExtra("email",chef_list.getEmail());
                i.putExtra("date_of_birth",chef_list.getDate_of_birth());
                i.putExtra("skills",chef_list.getSkills());
                i.putExtra("experience",chef_list.getExperience());
                i.putExtra("education",chef_list.getEducation());
                mctx.startActivity(i);
            }
        });

    }

    @Override
    public int getItemCount() {
        return chef_lists.size();
    }



    public class ViewHolder extends RecyclerView.ViewHolder  {
        private RelativeLayout chefcd;
        private TextView chefname;
        private ImageView chefimg;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            chefcd = (RelativeLayout)itemView.findViewById(R.id.chefcard);
            chefname = (TextView) itemView.findViewById(R.id.chefname);
            chefimg =(ImageView) itemView.findViewById(R.id.chefimage);

        }

    }




    public void setSearchOperation(List<Chef_list> newList){
        chef_lists = new ArrayList<>();
        chef_lists.addAll(newList);
        notifyDataSetChanged();
    }
}
