package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;



import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class Recipes_listview_adapter extends RecyclerView.Adapter<Recipes_listview_adapter.RecipesViewHolder> {
    private Context mctx;
    private List<Recipes_list> recipes_lists;


    public Recipes_listview_adapter(Context mctx, List<Recipes_list> recipes_lists) {
        this.mctx = mctx;
        this.recipes_lists = recipes_lists;

    }

    @NonNull
    @Override
    public RecipesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mctx);
        View view = inflater.inflate(R.layout.recipes_listview_design, null);
        final RecipesViewHolder recipesViewHolder = new RecipesViewHolder(view);
        recipesViewHolder.view_container.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent recipes = new Intent(mctx, Recipes_view.class);
                recipes.putExtra("id",recipes_lists.get(recipesViewHolder.getAdapterPosition()).getId());
                recipes.putExtra("recipe_name", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_name());
                recipes.putExtra("preparation_time", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_preparation_time());
                recipes.putExtra("cooking_time", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_cookingtime());
                recipes.putExtra("serves", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_serves());
                recipes.putExtra("ingredients", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_ingredients());
                recipes.putExtra("method", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getRecipe_method());
                recipes.putExtra("image", recipes_lists.get(recipesViewHolder.getAdapterPosition()).getImage());
                mctx.startActivity(recipes);
            }
        });
        return recipesViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecipesViewHolder holder, int position) {
        Recipes_list recipes_list = recipes_lists.get(position);
        Glide.with(mctx)
                .load(recipes_list.getImage())
                .into(holder.imageView);
        holder.textView.setText(recipes_list.getRecipe_name());


    }

    @Override
    public int getItemCount() {
        return recipes_lists.size();
    }

    public void setSearchOperation(List<Recipes_list> myList) {
        recipes_lists = new ArrayList<>();
        recipes_lists.addAll(myList);
        notifyDataSetChanged();
    }


    public class RecipesViewHolder extends RecyclerView.ViewHolder  {
       private ImageView imageView;
       private TextView textView;
       private RelativeLayout view_container;


        public RecipesViewHolder(@NonNull View itemView) {
            super(itemView);
            view_container = itemView.findViewById(R.id.re_contanir_ls);
            textView = itemView.findViewById(R.id.rec_recipe_textview_ls);
            imageView = itemView.findViewById(R.id.rec_recipeimageView_ls);

        }
    }

}




