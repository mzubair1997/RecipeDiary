package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v4.app.FragmentManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

public class User_Following_RecyclerView_adapter extends RecyclerView.Adapter<User_Following_RecyclerView_adapter.Follower_ViewHolder> {
    private Context mctx;
    private List<User_Chef_Following_List> chef_lists;
    FragmentManager manager ;

    public User_Following_RecyclerView_adapter(Context mctx,List<User_Chef_Following_List> chef_lists){
        this.mctx =mctx;
        this.chef_lists=chef_lists;
    }


    @NonNull
    @Override
    public Follower_ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view =LayoutInflater.from(parent.getContext()).inflate(R.layout.bookmarked_layout_design,null);
        final Follower_ViewHolder viewHolder = new Follower_ViewHolder(view);


        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull Follower_ViewHolder holder, int position) {
        final User_Chef_Following_List chef_list = chef_lists.get(position);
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

    public class Follower_ViewHolder extends RecyclerView.ViewHolder {
        private RelativeLayout chefcd;
        private TextView chefname;
        private ImageView chefimg;

        public Follower_ViewHolder(@NonNull View itemView) {
            super(itemView);
            chefcd = (RelativeLayout)itemView.findViewById(R.id.contanir_bkmk_ls);
            chefname = (TextView) itemView.findViewById(R.id.recipe_textview_bkmk_ls);
            chefimg =(ImageView) itemView.findViewById(R.id.recipeimageView_bkmk_ls);


        }
    }
}
