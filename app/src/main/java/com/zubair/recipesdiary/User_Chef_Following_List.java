package com.zubair.recipesdiary;

public class User_Chef_Following_List {
    public int getId() {
        return id;
    }

    public String getChef_registration_name() {
        return chef_registration_name;
    }

    public String getChef_name() {
        return chef_name;
    }

    public String getEmail() {
        return email;
    }

    public String getDate_of_birth() {
        return date_of_birth;
    }

    public String getSkills() {
        return skills;
    }

    public String getExperience() {
        return experience;
    }

    public String getEducation() {
        return education;
    }

    public String getImage() {
        return image;
    }

    private int id;
    private String chef_registration_name;
    private String chef_name;
    private String email;
    private String date_of_birth;
    private String skills;
    private String experience;
    private String education;
    private String image;

    public User_Chef_Following_List(int id, String chef_registration_name, String chef_name, String email, String date_of_birth, String skills, String experience, String education, String image) {
        this.id = id;
        this.chef_registration_name = chef_registration_name;
        this.chef_name = chef_name;
        this.email = email;
        this.date_of_birth = date_of_birth;
        this.skills = skills;
        this.experience = experience;
        this.education = education;
        this.image = image;
    }


}
