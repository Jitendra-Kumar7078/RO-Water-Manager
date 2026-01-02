package com.rowater.manager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.entity.Order;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

    List<Order> orderList;

    public OrderAdapter(List<Order> orderList) {
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_order, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Order o = orderList.get(position);

        h.tvCustomer.setText("Customer ID: " + o.customerId);
        h.tvSent.setText("Bottles Sent: " + o.bottlesSent);
        h.tvReceived.setText("Bottles Received: " + o.bottlesReceived);

        String date = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date(o.orderTime));

        h.tvDate.setText("Date: " + date);
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCustomer, tvSent, tvReceived, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCustomer = itemView.findViewById(R.id.tvCustomer);
            tvSent = itemView.findViewById(R.id.tvSent);
            tvReceived = itemView.findViewById(R.id.tvReceived);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
