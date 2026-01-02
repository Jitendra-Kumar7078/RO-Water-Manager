package com.rowater.manager.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.rowater.manager.data.entity.Order;

import java.util.List;

@Dao
public interface OrderDao {

    @Insert
    void insert(Order order);

    @Query("SELECT * FROM `Order`")
    List<Order> getAll();

    @Query("SELECT * FROM `Order` WHERE customerId = :custId ORDER BY orderTime DESC")
    List<Order> getOrdersByCustomer(int custId);



}
