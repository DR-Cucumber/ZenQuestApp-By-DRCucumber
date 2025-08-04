package com.ZenQuestAppByDRCucumber.ZenQuest;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.DcRowBinding;
import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.OnchainRowBinding;

import java.util.ArrayList;

public class OnchainAdapter extends RecyclerView.Adapter<OnchainAdapter.ViewHolder> {
    private ArrayList<OnchainModel> onList;

    ChangePointListener listener;

    public OnchainAdapter(ArrayList<OnchainModel> onList , ChangePointListener listener) {
        this.onList = onList;
        this.listener = listener;



    }


    @NonNull
    @Override
    public OnchainAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        OnchainRowBinding v = OnchainRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new OnchainAdapter.ViewHolder(v);

    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull OnchainAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.binding.onCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.binding.onCheck.setVisibility(View.GONE);
                holder.binding.onChecking.setVisibility(View.VISIBLE);
                Handler h = new Handler();
                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        holder.binding.onChecking.setVisibility(View.GONE);
                        holder.binding.onCompleted.setVisibility(View.VISIBLE);
                        listener.changePoint(onList.get(position).point);


                    }
                };h.postDelayed(r,3000);
            }
        });

        holder.binding.onTitle.setText(onList.get(position).title);
        holder.binding.descOn.setText(onList.get(position).desc);
        holder.binding.onPoint.setText(String.valueOf(onList.get(position).point));

    }

    @Override
    public int getItemCount() {
        return onList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public OnchainRowBinding binding;

        public ViewHolder(@NonNull OnchainRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

}
