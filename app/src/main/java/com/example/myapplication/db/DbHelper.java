package com.example.myapplication.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 2;
    private static final String DATABASE_NOMBRE = "Diccionario.db";
    public static final String TABLE_PALABRAS = "t_palabras";

    public DbHelper(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
    }

    // Este se va a ejecutar al momento de llamar a esta clase para que pueda crear la base de datos
    @Override
    public void onCreate(SQLiteDatabase SQLiteDatabase) {
        SQLiteDatabase.execSQL("CREATE TABLE " + TABLE_PALABRAS + "(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "palabra TEXT NOT NULL," +
                "definicion TEXT NOT NULL," +
                "latitud REAL," +
                "longitud REAL)");
    }


    // Se ejecuta cuando cambie la version de la Base de Datos.
    // Version 2: se agregan las columnas de ubicacion GPS sin borrar las palabras que ya existian
    @Override
    public void onUpgrade(SQLiteDatabase SQLiteDatabase, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            SQLiteDatabase.execSQL("ALTER TABLE " + TABLE_PALABRAS + " ADD COLUMN latitud REAL");
            SQLiteDatabase.execSQL("ALTER TABLE " + TABLE_PALABRAS + " ADD COLUMN longitud REAL");
        }
    }
}
