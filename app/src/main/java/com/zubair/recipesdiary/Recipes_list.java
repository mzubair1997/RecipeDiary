package com.zubair.recipesdiary;

public class Recipes_list {
    private int id;
    private String recipe_name;
    private String recipe_preparation_time;
    private String recipe_cookingtime;
    private String recipe_serves;
    private String recipe_ingredients;
    private String recipe_method;
    private String image;

    public Recipes_list(int id,String recipe_name,String recipe_preparation_time,String recipe_cookingtime,
                        String recipe_serves,String recipe_ingredients,String recipe_method,String image){
        this.id=id;
        this.recipe_name =recipe_name;
        this.recipe_preparation_time=recipe_preparation_time;
        this.recipe_cookingtime = recipe_cookingtime;
        this.recipe_serves= recipe_serves;
        this.recipe_ingredients=recipe_ingredients;
        this.recipe_method= recipe_method;
        this.image = image;
    }

    public int getId() {
        return id;
    }
    public String getRecipe_name(){
        return recipe_name;
    }
    public String getRecipe_preparation_time(){return recipe_preparation_time;}
    public String getRecipe_cookingtime(){return recipe_cookingtime;}
    public String getRecipe_serves(){return recipe_serves;}
    public String getRecipe_ingredients(){return recipe_ingredients;}
    public String getRecipe_method(){return recipe_method;}
    public String getImage(){
        return image;
    }

}
