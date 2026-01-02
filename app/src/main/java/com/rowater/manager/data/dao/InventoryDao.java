package com.rowater.manager.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.rowater.manager.data.entity.Inventory;

import java.util.List;

@Dao
public interface InventoryDao {

    @Insert
    void insert(Inventory inventory);

    @Update
    void update(Inventory inventory);

    @Query("SELECT * FROM Inventory WHERE itemType = :type LIMIT 1")
    Inventory getItem(String type);

    @Query("SELECT * FROM Inventory")
    List<Inventory> getAll();
}
