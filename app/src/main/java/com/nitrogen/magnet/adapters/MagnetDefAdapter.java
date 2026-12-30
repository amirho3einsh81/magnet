package com.nitrogen.magnet.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nitrogen.magnet.R;


public class MagnetDefAdapter extends RecyclerView.Adapter<MagnetDefAdapter.ViewHolder> {

        @NonNull
        @Override
        public MagnetDefAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_shimmer, parent, false);
            return new MagnetDefAdapter.ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull MagnetDefAdapter.ViewHolder holder, int position) {
        }

        @Override
        public int getItemCount() {
            return 4;
        }

        public class ViewHolder extends RecyclerView.ViewHolder {

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
            }
        }
    }

