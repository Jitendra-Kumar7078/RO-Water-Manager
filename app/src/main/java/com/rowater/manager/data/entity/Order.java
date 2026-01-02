package com.rowater.manager.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Order {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int customerId;

    public int bottlesSent;
    public int bottlesReceived;

    public int jugsSent;
    public int jugsReceived;

    public long orderTime; // System.currentTimeMillis()
}
