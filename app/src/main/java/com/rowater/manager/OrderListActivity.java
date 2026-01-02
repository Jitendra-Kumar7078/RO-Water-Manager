package com.rowater.manager;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Order;

import java.util.List;

public class OrderListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_list);

        recyclerView = findViewById(R.id.recyclerOrders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);

        List<Order> orders = db.orderDao().getAll();
        OrderAdapter adapter = new OrderAdapter(orders);
        recyclerView.setAdapter(adapter);
    }
}
