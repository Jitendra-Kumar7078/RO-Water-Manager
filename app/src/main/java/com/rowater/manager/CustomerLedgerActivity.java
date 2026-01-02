package com.rowater.manager;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Customer;
import com.rowater.manager.data.entity.Order;

import java.util.List;

public class CustomerLedgerActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView tvCustomerInfo;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_ledger);

        tvCustomerInfo = findViewById(R.id.tvCustomerInfo);
        recyclerView = findViewById(R.id.recyclerLedger);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);

        // 🔴 SAFETY CHECK 1: Intent data
        int customerId = getIntent().getIntExtra("customerId", -1);

        if (customerId == -1) {
            Toast.makeText(this, "Invalid Customer", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 🔴 SAFETY CHECK 2: Customer exists or not
        Customer c = db.customerDao().getById(customerId);
        if (c == null) {
            Toast.makeText(this, "Customer not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // ✅ Customer info
        tvCustomerInfo.setText(
                c.name + " | Pending Bottles: " + c.pendingBottle
        );

        // ✅ Orders list (safe)
        List<Order> orders = db.orderDao().getOrdersByCustomer(customerId);

        LedgerAdapter adapter = new LedgerAdapter(orders);
        recyclerView.setAdapter(adapter);
    }
}
