package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.List;

public class Chef_CRUD_Recipe_Video_Adapter extends RecyclerView.Adapter<Chef_CRUD_Recipe_Video_Adapter.Video_ViewHolder> {
     Context mctx;
     List<Chef_CRUD_Video_Recipe_List> video_recipe_lists;
    public Chef_CRUD_Recipe_Video_Adapter(Context mctx,List<Chef_CRUD_Video_Recipe_List> video_recipe_lists){
        this.mctx=mctx;
        this.video_recipe_lists=video_recipe_lists;
    }

    @NonNull
    @Override
    public Video_ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mctx);
        View view=inflater.inflate(R.layout.chef_crud_recipe_video_name_disgin,null);
        final Video_ViewHolder viewHolder = new Video_ViewHolder(view);
        viewHolder.clik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent curd_video=new Intent(mctx,Chef_CRUD_Recipe_Video_URL_Views.class);
                curd_video.putExtra("recipe_video_id",video_recipe_lists.get(viewHolder.getAdapterPosition()).getRecipe_video_Id());
                curd_video.putExtra("recipe_video_name",video_recipe_lists.get(viewHolder.getAdapterPosition()).getRecipe_video_names());
                curd_video.putExtra("recipe_video_url",video_recipe_lists.get(viewHolder.getAdapterPosition()).getRecipe_videos_url());
                mctx.startActivity(curd_video);
            }
        });

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull Video_ViewHolder holder, int position) {
        Chef_CRUD_Video_Recipe_List  chef_crud_video_recipe_list=video_recipe_lists.get(position);

        holder.videoname.setText(chef_crud_video_recipe_list.getRecipe_video_names());



    }

    @Override
    public int getItemCount() {
        return video_recipe_lists.size();
    }

    public class Video_ViewHolder extends RecyclerView.ViewHolder {
        RelativeLayout clik;
        TextView videoname;



        public Video_ViewHolder(@NonNull View itemView) {
            super(itemView);
            clik = itemView.findViewById(R.id.video_layout_disgin);
            videoname = itemView.findViewById(R.id.recipe_textview_video_disgin);

        }
    }
}
