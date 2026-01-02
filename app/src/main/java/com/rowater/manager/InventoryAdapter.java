package com.rowater.manager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.entity.Inventory;

import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ViewHolder> {

    List<Inventory> list;

    public InventoryAdapter(List<Inventory> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_inventory, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Inventory i = list.get(position);

        h.tvItem.setText("Item: " + i.itemType);
        h.tvTotal.setText("Total: " + i.totalQty);
        h.tvStock.setText("In Stock: " + i.inStockQty);
        h.tvWithCustomer.setText("With Customer: " + i.withCustomerQty);
        h.tvLost.setText("Lost: " + i.lostQty);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItem, tvTotal, tvStock, tvWithCustomer, tvLost;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItem = itemView.findViewById(R.id.tvItem);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvStock = itemView.findViewById(R.id.tvStock);
            tvWithCustomer = itemView.findViewById(R.id.tvWithCustomer);
            tvLost = itemView.findViewById(R.id.tvLost);
        }
    }
}
