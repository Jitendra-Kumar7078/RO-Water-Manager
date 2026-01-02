package com.rowater.manager.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.rowater.manager.data.dao.CustomerDao;
import com.rowater.manager.data.dao.OrderDao;
import com.rowater.manager.data.entity.Customer;
import com.rowater.manager.data.entity.Inventory;
import com.rowater.manager.data.dao.InventoryDao;
import com.rowater.manager.data.entity.Order;

import com.rowater.manager.data.entity.Bill;
import com.rowater.manager.data.dao.BillDao;




@Database(entities = {Customer.class, Inventory.class, Order.class,Bill.class}, version = 4)

public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract CustomerDao customerDao();
    public abstract InventoryDao inventoryDao();

    public abstract OrderDao orderDao();

    public abstract BillDao billDao();



    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "ro_water_db"
                    ).fallbackToDestructiveMigration() // 👈 MAGIC LINE
                    .allowMainThreadQueries()
                    .build();

        }
        return INSTANCE;
    }
}
