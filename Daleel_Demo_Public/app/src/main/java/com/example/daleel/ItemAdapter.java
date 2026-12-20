package com.example.daleel;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.MyHolder> {

    ArrayList<ItemModel> list;

    // 🔥 listener لتغيير الحالة
    OnStatusClickListener onStatusClickListener;

    public interface OnStatusClickListener {
        void onClick(ItemModel item);
    }

    public void setOnStatusClickListener(OnStatusClickListener listener){
        this.onStatusClickListener = listener;
    }

    public ItemAdapter(ArrayList<ItemModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);
        return new MyHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder h, int position) {
        ItemModel item = list.get(position);

        h.tvName.setText(item.getName());
        h.tvDesc.setText(item.getDesc());
        h.tvLocation.setText(item.getLocation());

        // ===================== حالة العنصر =====================
        String st = item.getStatus();
        if(st == null) st = "Status Not Specified";

        h.tvStatus.setText("Lost".equals(st) ? "مفقود" : "Found".equals(st) ? "تم العثور عليه" : "Received".equals(st) ? "تم الاستلام" : "غير محدد");

        switch (st){
            case "Found":
                h.tvStatus.setTextColor(Color.parseColor("#226744")); // أخضر
                break;
            case "Lost":
                h.tvStatus.setTextColor(Color.parseColor("#A23443")); // أحمر
                break;
            case "Received":
                h.tvStatus.setTextColor(Color.parseColor("#245B86")); // أزرق
                break;
            default:
                h.tvStatus.setTextColor(Color.parseColor("#625351")); // رمادي
        }

        // ===================== الضغط على status =====================
        h.tvStatus.setOnClickListener(v -> {
            if(onStatusClickListener != null){
                onStatusClickListener.onClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class MyHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvDesc, tvLocation, tvStatus;

        public MyHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvLocation = itemView.findViewById(R.id.tvLocation);

            // 🔥 مهم — موجود الآن في XML
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
