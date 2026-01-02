package com.rowater.manager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Customer;
import com.rowater.manager.data.entity.Inventory;

public class MainActivity extends AppCompatActivity {

    EditText etName, etMobile, etAddress;
    Button btnSave, btnView, btnInventory, btnOrder, btnOrderHistory; // 👈 btnOrderHistory added
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Input fields
        etName = findViewById(R.id.etName);
        etMobile = findViewById(R.id.etMobile);
        etAddress = findViewById(R.id.etAddress);

        // Buttons
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnViewCustomers);
        btnInventory = findViewById(R.id.btnInventory);
        btnOrder = findViewById(R.id.btnOrder);
        btnOrderHistory = findViewById(R.id.btnOrderHistory); // 👈 YAHAN add hua

        // Database
        db = AppDatabase.getInstance(this);

        // Inventory initialize
        setupInventory();

        // Save Customer
        btnSave.setOnClickListener(v -> {
            Customer c = new Customer();
            c.name = etName.getText().toString();
            c.mobile = etMobile.getText().toString();
            c.address = etAddress.getText().toString();
            c.pendingBottle = 0;
            c.pendingJug = 0;
            c.customerType = "HOUSE";

            db.customerDao().insert(c);
            Toast.makeText(this, "Customer Saved", Toast.LENGTH_SHORT).show();
        });

        // View Customers
        btnView.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CustomerListActivity.class));
        });

        // View Inventory
        btnInventory.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, InventoryActivity.class));
        });

        // Add Order (Delivery + Exchange)
        btnOrder.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, OrderActivity.class));
        });

        // 👇 Order History
        btnOrderHistory.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, OrderListActivity.class));
        });

        // Extra Bottle
        Button btnExtraBottle = findViewById(R.id.btnExtraBottle);
        btnExtraBottle.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ExtraBottleActivity.class))
        );

        //billing button
        Button btnBilling = findViewById(R.id.btnBilling);
        btnBilling.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BillingActivity.class))
        );

    }

    // 👇 METHOD onCreate ke bahar
    private void setupInventory() {

        if (db.inventoryDao().getItem("BOTTLE") == null) {
            Inventory bottle = new Inventory();
            bottle.itemType = "BOTTLE";
            bottle.totalQty = 100;
            bottle.inStockQty = 100;
            bottle.withCustomerQty = 0;
            bottle.lostQty = 0;
            db.inventoryDao().insert(bottle);
        }

        if (db.inventoryDao().getItem("JUG") == null) {
            Inventory jug = new Inventory();
            jug.itemType = "JUG";
            jug.totalQty = 50;
            jug.inStockQty = 50;
            jug.withCustomerQty = 0;
            jug.lostQty = 0;
            db.inventoryDao().insert(jug);
        }
    }
}
