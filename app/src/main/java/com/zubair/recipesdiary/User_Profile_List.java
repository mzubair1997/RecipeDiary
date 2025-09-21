package com.zubair.recipesdiary;

public class User_Profile_List {
   private int  user_profile_id ;
   private String user_name;
   private String user_email;
   private String user_dob;
   private String user_habits;
   private String user_education;
   private String user_image;
   public User_Profile_List(int user_profile_id,String user_name,String user_email,String user_dob,String user_habits,String user_education,String user_image){
       this.user_profile_id =user_profile_id;
       this.user_name =user_name;
       this.user_email =user_email;
       this.user_dob =user_dob;
       this.user_habits =user_habits;
       this.user_education=user_education;
       this.user_image =user_image;

   }

    public int getUser_profile_id() {
        return user_profile_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public String getUser_email() {
        return user_email;
    }

    public String getUser_dob() {
        return user_dob;
    }

    public String getUser_habits() {
        return user_habits;
    }

    public String getUser_education() {
        return user_education;
    }

    public String getUser_image() {
        return user_image;
    }
}
