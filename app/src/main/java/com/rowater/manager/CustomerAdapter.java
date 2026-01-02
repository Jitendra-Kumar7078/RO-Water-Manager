package com.rowater.manager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.entity.Customer;

import java.util.List;

import android.content.Intent;


public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.ViewHolder> {

    List<Customer> customerList;

    public CustomerAdapter(List<Customer> customerList) {
        this.customerList = customerList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_customer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Customer c = customerList.get(position);
        holder.tvName.setText(c.name);
        holder.tvMobile.setText("Mobile: " + c.mobile);
        holder.tvPending.setText(
                "Pending Bottles: " + c.pendingBottle +
                        " | Pending Jugs: " + c.pendingJug
        );
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), CustomerLedgerActivity.class);
            i.putExtra("customerId", c.id);
            v.getContext().startActivity(i);
        });

    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvMobile, tvPending;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvMobile = itemView.findViewById(R.id.tvMobile);
            tvPending = itemView.findViewById(R.id.tvPending);
        }
    }
}
