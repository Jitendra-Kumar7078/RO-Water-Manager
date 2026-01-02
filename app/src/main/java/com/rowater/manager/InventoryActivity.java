package com.rowater.manager;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Inventory;

import java.util.List;

public class InventoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);

        recyclerView = findViewById(R.id.recyclerInventory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);

        List<Inventory> list = db.inventoryDao().getAll();
        InventoryAdapter adapter = new InventoryAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
