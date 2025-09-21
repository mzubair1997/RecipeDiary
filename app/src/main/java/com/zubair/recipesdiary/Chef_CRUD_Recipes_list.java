package com.zubair.recipesdiary;

import com.google.gson.annotations.SerializedName;

public class Chef_CRUD_Recipes_list {
    @SerializedName("id")
    private int id;
    @SerializedName("curd_recipe_name")
    private String curd_recipe_name;
    private String curd_preparation_time;
    private String curd_cookingtime;
    private String curd_serves;
    private String curd_ingredients;
    private String curd_method;
    private String image;

    private String value;
    private String massage;

    public Chef_CRUD_Recipes_list(int id,String curd_recipe_name,String curd_preparation_time,String curd_cookingtime,
                                  String curd_serves,String curd_ingredients,String curd_method,String image){
        this.id=id;
        this.curd_recipe_name =curd_recipe_name;
        this.curd_preparation_time = curd_preparation_time;
        this.curd_cookingtime=curd_cookingtime;
        this.curd_serves =curd_serves;
        this.curd_ingredients=curd_ingredients;
        this.curd_method = curd_method;
        this.image = image;
    }
    public int getId(){return id;}
    public String getCurd_recipe_name(){return curd_recipe_name;}
    public String getCurd_preparation_time(){return curd_preparation_time;}
    public String getCurd_cookingtime(){return curd_cookingtime;}

    public String getCurd_serves() {return curd_serves;
    }

    public String getCurd_ingredients() { return curd_ingredients;
    }

    public String getCurd_method() {
        return curd_method;
    }

    public void setValue(String value) {
        this.value = value;
    }


    public String getImage() {
        return image;
    }

    public String getValue(){return value;}

    public String getMassage() {
        return massage;
    }
    public void setMassage(String massage) {
        this.massage = massage;
    }
}
