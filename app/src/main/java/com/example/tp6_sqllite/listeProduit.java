package com.example.tp6_sqllite;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class listeProduit extends AppCompatActivity {
    ListView ls;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_produit);

        h = new Helper(listeProduit.this);
        ls = findViewById(R.id.lst);

        Cursor c = h.getAllProducts();
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                listeProduit.this,
                R.layout.item,
                c,
                new String[]{"_id", "nom", "prix"},   // must match your column names
                new int[]{R.id.id, R.id.nom, R.id.prix},
                0);
        ls.setAdapter(adapter);

        ls.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TextView t = view.findViewById(R.id.id);
                Intent x = new Intent(listeProduit.this, DetailProduit.class);
                x.putExtra("id", t.getText().toString());
                startActivity(x);
            }
        });
    }
}