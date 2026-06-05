package com.example.hotelapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String NOM_BASE = "hotel.db";


    private static final int VERSION = 2;

    // Nom de la table
    public static final String TABLE_RESERVATION = "reservation";

    // Colonnes de la table
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    public static final String COL_TYPE = "type";
    public static final String COL_DATE = "date";
    public static final String COL_DETAILS = "details";
    public static final String COL_PRIX = "prix";
    public static final String COL_TELEPHONE = "telephone";
    public static final String COL_CARTE_CREDIT = "carte_credit";

    // Constructeur : on appelle super() avec le nom et la version
    public DatabaseHelper(Context context) {
        super(context, NOM_BASE, null, VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        // Requête SQL pour créer la table reservation
        String createTable = "CREATE TABLE " + TABLE_RESERVATION + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOM + " TEXT, "
                + COL_TYPE + " TEXT, "
                + COL_DATE + " TEXT, "
                + COL_DETAILS + " TEXT, "
                + COL_PRIX + " TEXT, "
                + COL_TELEPHONE + " TEXT, "
                + COL_CARTE_CREDIT + " TEXT"
                + ")";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESERVATION);
        onCreate(db);
    }

    public boolean ajouterReservation(String nom, String type, String date, String details, String prix, String telephone, String carteCreditMasquee) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NOM, nom);
        values.put(COL_TYPE, type);
        values.put(COL_DATE, date);
        values.put(COL_DETAILS, details);
        values.put(COL_PRIX, prix);
        values.put(COL_TELEPHONE, telephone);
        values.put(COL_CARTE_CREDIT, carteCreditMasquee);

        long resultat = db.insert(TABLE_RESERVATION, null, values);
        db.close();

        return resultat != -1;
    }

    public List<String[]> getToutesReservations() {
        List<String[]> liste = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        // SELECT * FROM reservation
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_RESERVATION, null);

        // On parcourt les résultats ligne par ligne
        if (cursor.moveToFirst()) {
            do {
                String[] reservation = new String[]{
                        cursor.getString(0), // id
                        cursor.getString(1), // nom
                        cursor.getString(2), // type
                        cursor.getString(3), // date
                        cursor.getString(4), // details
                        cursor.getString(5)  // prix
                };
                liste.add(reservation);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return liste;
    }

    public void supprimerTout() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_RESERVATION);
        db.close();
    }
}
