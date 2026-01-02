package com.rowater.manager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Order;
import com.rowater.manager.data.entity.Customer;
import com.rowater.manager.data.entity.Inventory;


public class OrderActivity extends AppCompatActivity {

    EditText etCustomerId, etBottleSent, etBottleReceived;
    Button btnSaveOrder;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etCustomerId = findViewById(R.id.etCustomerId);
        etBottleSent = findViewById(R.id.etBottleSent);
        etBottleReceived = findViewById(R.id.etBottleReceived);
        btnSaveOrder = findViewById(R.id.btnSaveOrder);

        db = AppDatabase.getInstance(this);

        btnSaveOrder.setOnClickListener(v -> saveOrder());
    }

    private void saveOrder() {

        int customerId = Integer.parseInt(etCustomerId.getText().toString());
        int sent = Integer.parseInt(etBottleSent.getText().toString());
        int received = Integer.parseInt(etBottleReceived.getText().toString());

        // 1️⃣ Save Order
        Order order = new Order();
        order.customerId = customerId;
        order.bottlesSent = sent;
        order.bottlesReceived = received;
        order.orderTime = System.currentTimeMillis();
        db.orderDao().insert(order);

        // 2️⃣ Update Inventory (BOTTLE)
        Inventory bottle = db.inventoryDao().getItem("BOTTLE");
        bottle.inStockQty = bottle.inStockQty - sent + received;
        bottle.withCustomerQty = bottle.withCustomerQty + (sent - received);
        db.inventoryDao().update(bottle);

        // 3️⃣ Update Customer Pending Bottle
        Customer customer = db.customerDao().getById(customerId);
        if (customer != null) {
            customer.pendingBottle = customer.pendingBottle + (sent - received);
            db.customerDao().update(customer);
        }

        Toast.makeText(this, "Order Saved & Updated", Toast.LENGTH_SHORT).show();
        finish();
    }

}
