package com.zubair.recipesdiary;

public class Chef_Recipes_Youtube_DataSetList {
    int id;
    String link;

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public Chef_Recipes_Youtube_DataSetList(int id,String link){
        this.link=link;
        this.id =id;


    }

    public int getId() {
        return id;
    }
}
