package com.zubair.recipesdiary;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.List;

public class YouTubeAdapter extends RecyclerView.Adapter<YouTubeViewHolder> {

    Context mctx;
    List<Chef_Recipes_Youtube_DataSetList> dataSetLists;

    public YouTubeAdapter(Context mctx, List<Chef_Recipes_Youtube_DataSetList> dataSetLists) {
        this.mctx = mctx;
        this.dataSetLists = dataSetLists;
    }

    @NonNull
    @Override
    public YouTubeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mctx).inflate(R.layout.recipes_youtube_video,parent,false);
        final YouTubeViewHolder youTubeViewHolder = new YouTubeViewHolder(view);


        return youTubeViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull YouTubeViewHolder holder, int position) {
        final Chef_Recipes_Youtube_DataSetList current =dataSetLists.get(position);
        holder.webView.loadUrl(current.getLink());
        holder.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(mctx,YouTube_Video_FullScreen.class);
                i.putExtra("recipe_video_url",current.getLink());
                mctx.startActivity(i);
            }
        });

    }

    @Override
    public int getItemCount() {
        return dataSetLists.size();
    }
}
