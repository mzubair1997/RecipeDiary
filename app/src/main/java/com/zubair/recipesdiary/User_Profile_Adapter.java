package com.zubair.recipesdiary;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

public class User_Profile_Adapter extends RecyclerView.Adapter<User_Profile_Adapter.ViewHolder> {
    Context context;
    List<User_Profile_List> user_profile_lists;

    public  User_Profile_Adapter(Context context,List<User_Profile_List> user_profile_lists){
        this.context=context;
        this.user_profile_lists =user_profile_lists;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.user_profile_desgin,null);
        final ViewHolder viewHolder = new ViewHolder(view);


        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
       final User_Profile_List list = user_profile_lists.get(position);
        Glide.with(context).load(list.getUser_image()).into(holder.user_image);
        holder.name.setText(list.getUser_name());
       holder.email.setText(list.getUser_email());
        holder.dob.setText(list.getUser_dob());
        holder.habits.setText(list.getUser_habits());
        holder.edu.setText(list.getUser_education());
    }

    @Override
    public int getItemCount() {
        return user_profile_lists.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView user_image;
        TextView name,email,dob,habits,edu;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            user_image =itemView.findViewById(R.id.userimg_prof);
           name = itemView.findViewById(R.id.user_pfnametext_prof);
           email =itemView.findViewById(R.id.user_emailtext_prof);
           dob = itemView.findViewById(R.id.user_pfdobtext_prof);
           habits =itemView.findViewById(R.id.habits_prof);
           edu =itemView.findViewById(R.id.user_eduction_prof);

        }
    }
}
