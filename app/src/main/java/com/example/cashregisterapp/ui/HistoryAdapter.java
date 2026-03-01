package com.example.cashregisterapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cashregisterapp.R;
import com.example.cashregisterapp.model.PurchaseHistory;

import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.VH> {

    public interface OnItemClick {
        void onClick(int position);
    }

    private final List<PurchaseHistory> items;
    private final OnItemClick listener;

    public HistoryAdapter(List<PurchaseHistory> items, OnItemClick listener) {
        this.items = items;
        this.listener = listener;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvQty, tvTotal;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvQty = itemView.findViewById(R.id.tvQty);
            tvTotal = itemView.findViewById(R.id.tvTotal);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        PurchaseHistory h = items.get(position);
        holder.tvName.setText(h.getName());
        holder.tvQty.setText("Qty: " + h.getQuantity());
        holder.tvTotal.setText(String.format(Locale.US, "%.2f", h.getTotalPrice()));

        holder.itemView.setOnClickListener(v -> listener.onClick(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}