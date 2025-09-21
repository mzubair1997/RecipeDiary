package com.zubair.recipesdiary.Recipes_Categories_Modul;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.zubair.recipesdiary.Bookmarked_recipes_view;
import com.zubair.recipesdiary.R;
import com.zubair.recipesdiary.Recpies_Categories_list;

import java.util.ArrayList;
import java.util.List;

public class FastFood_Recipes_Adapter extends RecyclerView.Adapter<FastFood_Recipes_Adapter.FastFood_ViewHolder> {
    Context mctx;
    List<Recpies_Categories_list> recpies_categories_lists;
    public FastFood_Recipes_Adapter(Context mctx,List<Recpies_Categories_list> recpies_categories_lists){
        this.mctx=mctx;
        this.recpies_categories_lists=recpies_categories_lists;
    }
    @NonNull
    @Override
    public FastFood_ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mctx);
        View view = inflater.inflate(R.layout.bookmarked_layout_design,null);
        final FastFood_ViewHolder fastFood_viewHolder = new FastFood_ViewHolder(view);
        fastFood_viewHolder.contanir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent bookmarked_recipeview = new Intent(mctx,Bookmarked_recipes_view.class);
                bookmarked_recipeview.putExtra("recipe_name",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getRecipe_name());
                bookmarked_recipeview.putExtra("preparation_time",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getPreparation_time());
                bookmarked_recipeview.putExtra("cooking_time",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getCookingtime());
                bookmarked_recipeview.putExtra("serves",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getServes());
                bookmarked_recipeview.putExtra("ingredients",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getIngredients());
                bookmarked_recipeview.putExtra("method",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getMethod());
                bookmarked_recipeview.putExtra("image",recpies_categories_lists.get(fastFood_viewHolder.getAdapterPosition()).getImage());
                mctx.startActivity(bookmarked_recipeview);
            }
        });

        return fastFood_viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull FastFood_ViewHolder holder, int position) {
        Recpies_Categories_list recpies_categories_list = recpies_categories_lists.get(position);
        Glide.with(mctx)
                .load(recpies_categories_list.getImage())
                .into(holder.imageView);
        holder.textView.setText(recpies_categories_list.getRecipe_name());


    }

    @Override
    public int getItemCount() {
        return recpies_categories_lists.size();
    }

    public class FastFood_ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        RelativeLayout contanir;

        public FastFood_ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.recipe_textview_bkmk_ls);
            imageView = itemView.findViewById(R.id.recipeimageView_bkmk_ls);
            contanir = itemView.findViewById(R.id.contanir_bkmk_ls);
        }
    }
    public void setSearchOperation(List<Recpies_Categories_list> newList){
        recpies_categories_lists= new ArrayList<>();
        recpies_categories_lists.addAll(newList);
        notifyDataSetChanged();
    }
}
