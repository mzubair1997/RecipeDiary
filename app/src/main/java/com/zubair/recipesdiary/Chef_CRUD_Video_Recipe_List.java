package com.zubair.recipesdiary;

public class Chef_CRUD_Video_Recipe_List {
    private int recipe_video_id;
    private String recipe_video_names;
    private  String recipe_videos_url;

    public Chef_CRUD_Video_Recipe_List(int recipe_video_id,String recipe_video_names,String recipe_videos_url){
        this.recipe_video_id=recipe_video_id;
        this.recipe_video_names=recipe_video_names;
        this.recipe_videos_url=recipe_videos_url;
    }


    public int getRecipe_video_Id() {
        return recipe_video_id;
    }

    public String getRecipe_video_names() {
        return recipe_video_names;
    }

    public String getRecipe_videos_url() {
        return recipe_videos_url;
    }
}
