package com.rowater.manager.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Customer {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String address;
    public String mobile;

    public int pendingBottle;
    public int pendingJug;

    public String customerType; // SHOP / HOUSE / FUNCTION
}
