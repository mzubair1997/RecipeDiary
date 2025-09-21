package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class Favorite_Recipes_Adapter extends RecyclerView.Adapter<Favorite_Recipes_Adapter.FavoriteViewHolder> {
    private Context mctx;
    private List<Recpies_Categories_list> fav_Recipes_List;

    public Favorite_Recipes_Adapter(Context mctx,List<Recpies_Categories_list> fav_Recipes_List){
        this.mctx = mctx;
        this.fav_Recipes_List = fav_Recipes_List;
    }
    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mctx);
        View view=inflater.inflate(R.layout.bookmarked_layout_design,null);
        final FavoriteViewHolder favoriteViewHolder = new FavoriteViewHolder(view);
        favoriteViewHolder.textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent bookmarked_recipeview = new Intent(mctx,Bookmarked_recipes_view.class);
                bookmarked_recipeview.putExtra("recipe_name",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getRecipe_name());
                bookmarked_recipeview.putExtra("preparation_time",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getPreparation_time());
                bookmarked_recipeview.putExtra("cooking_time",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getCookingtime());
                bookmarked_recipeview.putExtra("serves",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getServes());
                bookmarked_recipeview.putExtra("ingredients",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getIngredients());
                bookmarked_recipeview.putExtra("method",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getMethod());
                bookmarked_recipeview.putExtra("image",fav_Recipes_List.get(favoriteViewHolder.getAdapterPosition()).getImage());
                mctx.startActivity(bookmarked_recipeview);
            }
        });
        return favoriteViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        Recpies_Categories_list recpies_categories_list=fav_Recipes_List.get(position);
        Glide.with(mctx)
                .load(recpies_categories_list.getImage())
                .into(holder.imageView);
        holder.textView.setText(recpies_categories_list.getRecipe_name());


    }

    @Override
    public int getItemCount() {
        return fav_Recipes_List.size();
    }

    public class FavoriteViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        public FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.recipe_textview_bkmk_ls);
            imageView = itemView.findViewById(R.id.recipeimageView_bkmk_ls);
        }
    }
    public void setfavSearchOperation(List<Recpies_Categories_list> newList){
        fav_Recipes_List = new ArrayList<>();
        fav_Recipes_List.addAll(newList);
        notifyDataSetChanged();
    }
}
