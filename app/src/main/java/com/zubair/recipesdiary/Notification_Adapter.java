package com.zubair.recipesdiary;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

public class Notification_Adapter extends RecyclerView.Adapter<Notification_Adapter.NotificationViewHolder> {
    private Context mctx;
    private List<Notification_list> notification_lists;

    public Notification_Adapter(Context mctx,List<Notification_list> notification_lists){
        this.mctx=mctx;
        this.notification_lists=notification_lists;
    }



    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater =LayoutInflater.from(mctx) ;
        View view=inflater.inflate(R.layout.notification_desgin,null);
        NotificationViewHolder notificationViewHolder =new NotificationViewHolder(view);


        return notificationViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        Notification_list notification_list = notification_lists.get(position);
        Glide.with(mctx)
                .load(notification_list.getImage())
                .into(holder.img);
        holder.textView.setText(notification_list.getRecipe_name_notif());
    }

    @Override
    public int getItemCount() {
        return notification_lists.size();
    }

    public class NotificationViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView textView;
        public NotificationViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.recipe_textview_notif);
            img= itemView.findViewById(R.id.recipeimageView_notif);

        }
    }
}
