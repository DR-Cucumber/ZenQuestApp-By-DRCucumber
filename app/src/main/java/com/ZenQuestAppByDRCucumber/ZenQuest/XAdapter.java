package com.ZenQuestAppByDRCucumber.ZenQuest;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.XRowBinding;

import java.util.ArrayList;
import java.util.HashMap;

public class XAdapter extends RecyclerView.Adapter<XAdapter.ViewHolder> {
    private ArrayList<XModel> xList;
    Activity activity;
    ChangePointListener listener;

    public XAdapter(ArrayList<XModel> xList , Activity activity , ChangePointListener listener) {
        this.xList = xList;
        this.activity = activity;
        this.listener = listener;



    }


    @NonNull
    @Override
    public XAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        XRowBinding v = XRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new XAdapter.ViewHolder(v);

    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull XAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.binding.xOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.binding.xOpen.setVisibility(View.GONE);
                holder.binding.xCheck.setVisibility(View.VISIBLE);
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(xList.get(position).link));
                activity.startActivity(intent);
            }
        });
        holder.binding.xCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                holder.binding.xCheck.setVisibility(View.GONE);
                holder.binding.xChecking.setVisibility(View.VISIBLE);
                Handler h = new Handler();
                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        holder.binding.xChecking.setVisibility(View.GONE);
                        holder.binding.xCompleted.setVisibility(View.VISIBLE);
                        listener.changePoint(xList.get(position).point);


                    }
                };h.postDelayed(r,3000);
            }
        });

        switch (xList.get(position).type){
            case "like":
                holder.binding.xOpen.setText("Like");
                break;
            case "retweet":
                holder.binding.xOpen.setText("Retweet");
                break;
            case "comment":
                holder.binding.xOpen.setText("Comment");
                break;
            default:
                break;
        }
        holder.binding.xTitle.setText(xList.get(position).title);
        holder.binding.descX.setText(xList.get(position).desc);
        holder.binding.xPoint.setText(String.valueOf(xList.get(position).point));
    }

    @Override
    public int getItemCount() {
        return xList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public XRowBinding binding;

        public ViewHolder(@NonNull XRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

}