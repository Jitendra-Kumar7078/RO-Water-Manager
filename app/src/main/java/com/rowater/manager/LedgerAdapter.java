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

public class LedgerAdapter extends RecyclerView.Adapter<LedgerAdapter.ViewHolder> {

    List<Order> list;

    public LedgerAdapter(List<Order> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_ledger, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Order o = list.get(position);

        String text =
                "Sent: " + o.bottlesSent +
                        " | Received: " + o.bottlesReceived +
                        " | Balance: " + (o.bottlesSent - o.bottlesReceived);

        h.tvEntry.setText(text);

        String date = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date(o.orderTime));

        h.tvDate.setText(date);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEntry, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEntry = itemView.findViewById(R.id.tvEntry);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
