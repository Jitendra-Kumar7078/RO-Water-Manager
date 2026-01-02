package com.rowater.manager;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Customer;

import java.util.List;

public class CustomerListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_list);

        recyclerView = findViewById(R.id.recyclerCustomers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);

        List<Customer> customers = db.customerDao().getAllCustomers();

        CustomerAdapter adapter = new CustomerAdapter(customers);
        recyclerView.setAdapter(adapter);
    }
}
