package com.dsi.listdepays;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listePays);
        PaysDbHelper paysHelper= new PaysDbHelper (this);
        SQLiteDatabase db = paysHelper.getWritableDatabase();

        List<Pays> arrayListeP = paysHelper.affichePays(db);

        PaysAdapter adapter=new PaysAdapter(this,arrayListeP);
        listView.setAdapter(adapter);


    }
}
