package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class Chef_CRUD_Recipes_Adapter extends RecyclerView.Adapter<Chef_CRUD_Recipes_Adapter.Chef_CURD_ViewHolder> {
    private Context mctx;
    private List<Chef_CRUD_Recipes_list> chef_crud_recipes_lists;

    public Chef_CRUD_Recipes_Adapter(Context mctx,List<Chef_CRUD_Recipes_list> chef_crud_recipes_lists ){
        this.mctx = mctx;
        this.chef_crud_recipes_lists=chef_crud_recipes_lists;
    }
    @NonNull
    @Override
    public Chef_CURD_ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mctx);
        View view=inflater.inflate(R.layout.bookmarked_layout_design,null);
        final Chef_CURD_ViewHolder chef_curd_viewHolder = new Chef_CURD_ViewHolder(view);
        chef_curd_viewHolder.textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent crud_recipeview = new Intent(mctx,Chef_CURD_Recipes_view.class);
                crud_recipeview.putExtra("id",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getId());
                crud_recipeview.putExtra("recipe_name",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_recipe_name());
                crud_recipeview.putExtra("preparation_time",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_preparation_time());
                crud_recipeview.putExtra("cooking_time",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_cookingtime());
                crud_recipeview.putExtra("serves",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_serves());
                crud_recipeview.putExtra("ingredients",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_ingredients());
                crud_recipeview.putExtra("method",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getCurd_method());
                crud_recipeview.putExtra("image",chef_crud_recipes_lists.get(chef_curd_viewHolder.getAdapterPosition()).getImage());
                mctx.startActivity(crud_recipeview);

            }
        });
        return chef_curd_viewHolder;
    }


    @Override
    public void onBindViewHolder(@NonNull Chef_CURD_ViewHolder holder, int position) {
    Chef_CRUD_Recipes_list chef_crud_recipes_list = chef_crud_recipes_lists.get(position);
        Glide.with(mctx)
                .load(chef_crud_recipes_list.getImage())
                .into(holder.imageView);
        holder.textView.setText(chef_crud_recipes_list.getCurd_recipe_name());
    }

    @Override
    public int getItemCount() {
        return chef_crud_recipes_lists.size();
    }



    public class Chef_CURD_ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        public Chef_CURD_ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.recipe_textview_bkmk_ls);
            imageView = itemView.findViewById(R.id.recipeimageView_bkmk_ls);
        }
    }
    public void setSearchOperation(List<Chef_CRUD_Recipes_list> lists) {
        chef_crud_recipes_lists =new ArrayList<>();
        chef_crud_recipes_lists.addAll(lists);
        notifyDataSetChanged();

    }
}
