package com.example.dressfit;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class ClothingItem {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String brand;
    public String category;
    public String size;
    public String description;
    public String imagePath;
    public String barcode;
}
