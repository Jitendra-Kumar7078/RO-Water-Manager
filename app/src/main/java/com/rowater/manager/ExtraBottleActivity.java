package com.rowater.manager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Customer;
import com.rowater.manager.data.entity.Inventory;

public class ExtraBottleActivity extends AppCompatActivity {

    EditText etCustomerId, etExtraQty;
    Button btnExtraGiven, btnMarkLost;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_extra_bottle);

        etCustomerId = findViewById(R.id.etCustomerId);
        etExtraQty = findViewById(R.id.etExtraQty);
        btnExtraGiven = findViewById(R.id.btnExtraGiven);
        btnMarkLost = findViewById(R.id.btnMarkLost);

        db = AppDatabase.getInstance(this);

        btnExtraGiven.setOnClickListener(v -> extraGiven());
        btnMarkLost.setOnClickListener(v -> markLost());
    }

    private void extraGiven() {
        int customerId = Integer.parseInt(etCustomerId.getText().toString());
        int qty = Integer.parseInt(etExtraQty.getText().toString());

        Inventory bottle = db.inventoryDao().getItem("BOTTLE");
        Customer customer = db.customerDao().getById(customerId);

        if (bottle == null || customer == null) {
            Toast.makeText(this, "Invalid data", Toast.LENGTH_SHORT).show();
            return;
        }

        bottle.inStockQty -= qty;
        bottle.withCustomerQty += qty;
        db.inventoryDao().update(bottle);

        customer.pendingBottle += qty;
        db.customerDao().update(customer);

        Toast.makeText(this, "Extra Bottle Given", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void markLost() {
        int qty = Integer.parseInt(etExtraQty.getText().toString());

        Inventory bottle = db.inventoryDao().getItem("BOTTLE");
        if (bottle == null) return;

        bottle.lostQty += qty;
        db.inventoryDao().update(bottle);

        Toast.makeText(this, "Bottle Marked Lost", Toast.LENGTH_SHORT).show();
        finish();
    }
}
