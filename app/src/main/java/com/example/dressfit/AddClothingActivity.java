package com.example.dressfit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AddClothingActivity extends AppCompatActivity {
    private AppDatabase db;
    private static final int BARCODE_REQUEST = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_clothing);

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "dressfit-db")
                .allowMainThreadQueries()
                .build();

        EditText etBrand = findViewById(R.id.etBrand);
        EditText etCategory = findViewById(R.id.etCategory);
        EditText etSize = findViewById(R.id.etSize);
        EditText etDescription = findViewById(R.id.etDescription);
        EditText etBarcode = findViewById(R.id.etBarcode);
        Button btnScan = findViewById(R.id.btnScan);
        Button btnSave = findViewById(R.id.btnSave);

        btnScan.setOnClickListener(v -> {
            Intent intent = new Intent(this, BarcodeScannerActivity.class);
            startActivityForResult(intent, BARCODE_REQUEST);
        });

        btnSave.setOnClickListener(v -> {
            ClothingItem item = new ClothingItem();
            item.brand = etBrand.getText().toString();
            item.category = etCategory.getText().toString();
            item.size = etSize.getText().toString();
            item.description = etDescription.getText().toString();
            item.barcode = etBarcode.getText().toString();

            db.clothingItemDao().insert(item);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == BARCODE_REQUEST && resultCode == RESULT_OK && data != null) {
            String barcode = data.getStringExtra("barcode");
            EditText etBarcode = findViewById(R.id.etBarcode);
            etBarcode.setText(barcode);
        }
    }
}
