package com.example.tp6_sqllite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nom, prix;
    Button b;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        h = new Helper(MainActivity.this);
        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        b = findViewById(R.id.add);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Produit p = new Produit(nom.getText().toString(),
                        Double.parseDouble(prix.getText().toString()));
                h.insertProduct(p);
                Intent i = new Intent(MainActivity.this, listeProduit.class);
                startActivity(i);
            }
        });
    }
}