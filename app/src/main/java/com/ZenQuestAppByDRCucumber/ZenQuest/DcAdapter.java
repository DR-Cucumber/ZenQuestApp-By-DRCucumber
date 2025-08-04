package com.ZenQuestAppByDRCucumber.ZenQuest;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.DcRowBinding;
import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.XRowBinding;

import java.util.ArrayList;

public class DcAdapter extends RecyclerView.Adapter<DcAdapter.ViewHolder> {
    private ArrayList<DcModel> dcList;

    ChangePointListener listener;

    public DcAdapter(ArrayList<DcModel> dcList , ChangePointListener listener) {
        this.dcList = dcList;
        this.listener = listener;



    }


    @NonNull
    @Override
    public DcAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        DcRowBinding v = DcRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new DcAdapter.ViewHolder(v);

    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull DcAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.binding.dcCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.binding.dcCheck.setVisibility(View.GONE);
                holder.binding.dcChecking.setVisibility(View.VISIBLE);
                Handler h = new Handler();
                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        holder.binding.dcChecking.setVisibility(View.GONE);
                        holder.binding.dcCompleted.setVisibility(View.VISIBLE);
                        listener.changePoint(dcList.get(position).point);


                    }
                };h.postDelayed(r,3000);
            }
        });

        holder.binding.dcTitle.setText(dcList.get(position).title);
        holder.binding.descDc.setText(dcList.get(position).desc);
        holder.binding.dcPoint.setText(String.valueOf(dcList.get(position).point));

    }

    @Override
    public int getItemCount() {
        return dcList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public DcRowBinding binding;

        public ViewHolder(@NonNull DcRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

}
