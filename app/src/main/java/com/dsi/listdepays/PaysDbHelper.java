package com.dsi.listdepays;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class PaysDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "paysdb";
    private static final int DATABASE_VERSION =1 ;
    public PaysDbHelper (Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PAYS_TABLE = "CREATE TABLE Pays (" +

                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT NOT NULL,"+
                "population integer,"+
                "image INT)";

        db.execSQL(CREATE_PAYS_TABLE);
        ajoutPays(new Pays("Tunisia", 20,R.drawable.tunisie),db);
        ajoutPays(new Pays("Algérie", 41,R.drawable.algerie),db);
        ajoutPays(new Pays("egypt", 20,R. drawable.egypte),db);


    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + "pays");

        onCreate(db);
    }


    public void ajoutPays(Pays p,SQLiteDatabase db){

        ContentValues valeurs = new ContentValues();
        valeurs.putNull("_id");
        valeurs.put("nom", p.getNom());
        valeurs.put("population", p.getPopulation());
                valeurs.put("image", p.getImage());
                        db.insert("Pays", null, valeurs);

    }
    public void updatePays(Pays p){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valeurs = new ContentValues();
        valeurs.put("nom", p.getNom());
        valeurs.put("population", p.getPopulation());
                db.update( "pays", valeurs, "_id=?", new String[] {String.valueOf(p.get_id())}); }

    public void detelePays(Pays p){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("pays", "_id BETWEEN ? AND ?",new String[]{"5","8"});
    }
    public List<Pays> affichePays(SQLiteDatabase db) {

        List<Pays> paysList = new ArrayList<Pays>();

        db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM Pays";
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor.moveToFirst()) {
            do {
                Pays p = new Pays();
                p.set_id(Integer.parseInt(cursor.getString(0)));
                p.setNom(cursor.getString(1));
                p.setPopulation(Integer.parseInt(cursor.getString(2)));

                p.setImage(Integer.parseInt(cursor.getString(3)));
                paysList.add(p);
            } while (cursor.moveToNext());
        }

        return paysList;
    }


}
