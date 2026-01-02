package com.rowater.manager.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.rowater.manager.data.entity.Bill;

import java.util.List;

@Dao
public interface BillDao {

    @Insert
    void insert(Bill bill);

    @Query("SELECT * FROM Bill WHERE customerId = :custId")
    List<Bill> getBillsByCustomer(int custId);
}
