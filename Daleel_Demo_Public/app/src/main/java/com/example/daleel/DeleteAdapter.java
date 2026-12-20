package com.example.daleel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DeleteAdapter extends RecyclerView.Adapter<DeleteAdapter.ViewHolder> {

    ArrayList<ItemModel> list;
    OnDeleteClick listener;

    public interface OnDeleteClick {
        void onDelete(String key);
    }

    public DeleteAdapter(ArrayList<ItemModel> list, OnDeleteClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.delete_row, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemModel item = list.get(position);

        holder.txtName.setText(item.name);

        holder.btnDelete.setOnClickListener(v -> {
            listener.onDelete(item.key);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtDeleteName);
            btnDelete = itemView.findViewById(R.id.btnDeleteFinal);
        }
    }

}