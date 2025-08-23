package com.example.dressfit;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {ClothingItem.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ClothingItemDao clothingItemDao();
}
