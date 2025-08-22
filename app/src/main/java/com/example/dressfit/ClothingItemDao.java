package com.example.dressfit;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ClothingItemDao {
    @Insert
    void insert(ClothingItem item);

    @Query("SELECT * FROM ClothingItem")
    List<ClothingItem> getAll();

    @Query("DELETE FROM ClothingItem")
    void deleteAll();
}
