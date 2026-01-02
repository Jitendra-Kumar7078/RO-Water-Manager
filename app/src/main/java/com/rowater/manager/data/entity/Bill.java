package com.rowater.manager.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Bill {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int customerId;

    public int totalBottles;
    public int bottleRate;

    public int totalAmount;
    public int paidAmount;
    public int dueAmount;

    public String month;   // e.g. "Jan-2026"
    public long billTime;
}
