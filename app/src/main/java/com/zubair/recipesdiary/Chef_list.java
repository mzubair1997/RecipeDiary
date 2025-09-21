package com.zubair.recipesdiary;

public class Chef_list {
    private int id;
    private String chef_registration_name;
    private String chef_name;
    private String email;
    private String date_of_birth;
    private String skills;
    private String experience;
    private String education;
    private String image;

    public void setId(int id){
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setChef_registration_name(String chef_registration_name){
        this.chef_registration_name=chef_registration_name;}
        public String getChef_registration_name(){
        return chef_registration_name;
        }

    public void setChef_name(String chef_name)
   {
       this.chef_name=chef_name;
   }
    public String getChef_name(){
        return chef_name;
    }

    public void setEmail(String email){this.email =email;}
    public String getEmail(){return  email;}

    public void setDate_of_birth(String date_of_birth){this.date_of_birth =date_of_birth;}
    public String getDate_of_birth(){return  date_of_birth;}

    public void setSkills(String skills){this.skills =skills;}
    public String getSkills(){return  skills;}


    public void setExperience(String experience){this.experience =experience;}
    public String getExperience(){return  experience;}


    public void setEducation(String education){this.education =education;}
    public String getEducation(){return  education;}

    public void setImage(String image){
        this.image=image;
    }
    public String getImage(){
        return image;
    }

}
