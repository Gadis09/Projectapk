package com.example.projectapk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AngkaAdapter extends RecyclerView.Adapter<AngkaAdapter.ViewHolder> {

    private final List<String> angkaList;
    private final OnAngkaClickListener listener;

    public interface OnAngkaClickListener {
        void onAngkaClick(String angka);
    }

    public AngkaAdapter(List<String> angkaList, OnAngkaClickListener listener) {
        this.angkaList = angkaList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_angka, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String angka = angkaList.get(position);
        holder.txtAngka.setText(angka);
        holder.itemView.setOnClickListener(v -> listener.onAngkaClick(angka));
    }

    @Override
    public int getItemCount() {
        return angkaList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtAngka;
        ViewHolder(View itemView) {
            super(itemView);
            txtAngka = itemView.findViewById(R.id.txtAngka);
        }
    }
}

