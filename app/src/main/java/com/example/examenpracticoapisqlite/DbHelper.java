package com.example.examenpracticoapisqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.examenpracticoapisqlite.Empresa;

import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper(@Nullable Context context) {
        super(context, "Helper.db", null, 2);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE empresas(" +
                "idEmpresa INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL," +
                "telefonos TEXT  NOT NULL,"+
                "domicilio TEXT  NOT NULL,"+
                "observaciones TEXT  NOT NULL,"+
                "contacto TEXT  NOT NULL,"+
                "abreviatura TEXT  NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS empresas");
        onCreate(db);
    }

    public boolean insertarEmpresa(String nombre, String telefonos, String domicilio, String observaciones, String contacto, String abreviatura){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("telefonos", telefonos);
        values.put("domicilio", domicilio);
        values.put("observaciones", observaciones);
        values.put("contacto", contacto);
        values.put("abreviatura", abreviatura);

        long resultado = db.insert("empresas", null, values);
        return resultado != -1;
    }

    public ArrayList<Empresa> obtenerEmpresas(){
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM empresas", null);

        if(cursor.moveToFirst()){
            do{
                Empresa empresa = new Empresa();
                empresa.setIdEmpresa(cursor.getInt(0));
                empresa.setNombre(cursor.getString(1));
                empresa.setTelefonos(cursor.getString(2));
                empresa.setObservaciones(cursor.getString(3));
                empresa.setContacto(cursor.getString(4));
                empresa.setAbreviatura(cursor.getString(5));
                lista.add(empresa);
            }while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}