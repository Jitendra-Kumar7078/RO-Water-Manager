package com.rowater.manager;

import android.content.Intent;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rowater.manager.data.database.AppDatabase;
import com.rowater.manager.data.entity.Bill;
import com.rowater.manager.data.entity.Order;

import java.util.List;

public class BillingActivity extends AppCompatActivity {

    Button btnShareBill;

    EditText etCustomerId, etMonth, etBottleRate, etPaidAmount;
    Button btnCalculate;
    TextView tvResult;



    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_billing);

        etCustomerId = findViewById(R.id.etCustomerId);
        etMonth = findViewById(R.id.etMonth);
        etBottleRate = findViewById(R.id.etBottleRate);
        etPaidAmount = findViewById(R.id.etPaidAmount);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);
        btnShareBill = findViewById(R.id.btnShareBill);
        btnShareBill.setOnClickListener(v -> shareBill());


        db = AppDatabase.getInstance(this);

        btnCalculate.setOnClickListener(v -> calculateBill());

    }

    private void calculateBill() {

        int customerId = Integer.parseInt(etCustomerId.getText().toString());
        String month = etMonth.getText().toString();
        int rate = Integer.parseInt(etBottleRate.getText().toString());
        int paid = Integer.parseInt(etPaidAmount.getText().toString());

        // 🔹 Get all orders of this customer
        List<Order> orders = db.orderDao().getOrdersByCustomer(customerId);

        int totalBottles = 0;
        for (Order o : orders) {
            totalBottles += o.bottlesSent;
        }

        int totalAmount = totalBottles * rate;
        int due = totalAmount - paid;

        // 🔹 Save Bill
        Bill bill = new Bill();
        bill.customerId = customerId;
        bill.totalBottles = totalBottles;
        bill.bottleRate = rate;
        bill.totalAmount = totalAmount;
        bill.paidAmount = paid;
        bill.dueAmount = due;
        bill.month = month;
        bill.billTime = System.currentTimeMillis();

        db.billDao().insert(bill);

        // 🔹 Show Result
        tvResult.setText(
                "Total Bottles: " + totalBottles +
                        "\nTotal Amount: ₹" + totalAmount +
                        "\nPaid: ₹" + paid +
                        "\nDue: ₹" + due
        );

        Toast.makeText(this, "Bill Calculated & Saved", Toast.LENGTH_SHORT).show();
    }

    private void shareBill() {

        String billText =
                "💧 RO WATER BILL 💧\n\n" +
                        "Customer ID: " + etCustomerId.getText().toString() + "\n" +
                        "Month: " + etMonth.getText().toString() + "\n\n" +
                        tvResult.getText().toString() +
                        "\n\nThank you 🙏";

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, billText);

        startActivity(Intent.createChooser(intent, "Share Bill via"));
    }

}
