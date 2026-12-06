package com.example.tp6_sqllite;

import static android.os.Build.VERSION_CODES_FULL.R;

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
        ls=findViewById(R.id.lst);
        Cursor c=h.getAllProducts();
        SimpleCursorAdapter adapter=new SimpleCursorAdapter(listeProduit.this,R.layout.item,c,
                new String[]{c.getColumnName(0),(c.getColumnName(1)),c.getColumnName(2)},
                new int[]{R.id.id,R.id.nom,R.id.prix},1);
        ls.setAdapter(adapter);
        ls.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            //AdapterView<?> represente la vue qui contient les elements affichés à travers un adapter
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                TextView t = view.findViewById(R.id.id);
                Intent x = new Intent(listeProduit.this, DetailProduit.class);
                x.putExtra("id", t.getText().toString());
                startActivity(x);

            }
        });
    }
}
