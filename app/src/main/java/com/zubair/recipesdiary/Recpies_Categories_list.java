package com.zubair.recipesdiary;

public class Recpies_Categories_list {
    private int id;
    private String recipe_name;
    private String preparation_time;
    private String cookingtime;
    private String serves;
    private String ingredients;
    private String method;
    private String image;
    public Recpies_Categories_list(int id,String recipe_name,String preparation_time,String cookingtime,
                                   String serves,String ingredients,String method,String image){
        this.id=id;
        this.recipe_name =recipe_name;
        this.preparation_time = preparation_time;
        this.cookingtime=cookingtime;
        this.serves =serves;
        this.ingredients=ingredients;
        this.method = method;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public String getRecipe_name() {
        return recipe_name;
    }

    public String getCookingtime() {
        return cookingtime;
    }

    public String getServes() {
        return serves;
    }

    public String getPreparation_time() {
        return preparation_time;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getMethod() {
        return method;
    }

    public String getImage() {
        return image;
    }
}
