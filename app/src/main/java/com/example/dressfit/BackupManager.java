package com.example.dressfit;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.List;

public class BackupManager {
    private static final String BACKUP_FILE = "dressfit_backup.json";

    public static void exportData(Context context, List<ClothingItem> items) throws Exception {
        Gson gson = new Gson();
        String json = gson.toJson(items);
        File file = new File(context.getFilesDir(), BACKUP_FILE);
        FileWriter writer = new FileWriter(file);
        writer.write(json);
        writer.close();
    }

    public static List<ClothingItem> importData(Context context) throws Exception {
        Gson gson = new Gson();
        File file = new File(context.getFilesDir(), BACKUP_FILE);
        FileReader reader = new FileReader(file);
        Type type = new TypeToken<List<ClothingItem>>(){}.getType();
        List<ClothingItem> list = gson.fromJson(reader, type);
        reader.close();
        return list;
    }
}
