package com.zubair.recipesdiary;

public class Notification_list {
    private int id;
    private String recipe_name_notif;
    private String image;

    public Notification_list(int id,String recipe_name_notif,String image){
        this.id=id;
        this.recipe_name_notif=recipe_name_notif;
        this.image=image;
    }

    public int getId() {
        return id;
    }

    public String getRecipe_name_notif() {
        return recipe_name_notif;
    }

    public String getImage() {
        return image;
    }
}
