package com.rowater.manager.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Inventory {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String itemType; // BOTTLE / JUG / DISPENSER

    public int totalQty;
    public int inStockQty;
    public int withCustomerQty;
    public int lostQty;
}
