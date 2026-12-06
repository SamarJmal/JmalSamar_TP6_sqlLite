package com.example.tp6_sqllite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class DetailProduit extends AppCompatActivity {
    EditText nom, prix;
    Button modi, sup;
    String id;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produit);

        h = new Helper(DetailProduit.this);
        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        modi = findViewById(R.id.modi);
        sup = findViewById(R.id.sup);
        id = getIntent().getStringExtra("id");

        //Recupérer le produit souhaité par son id
        Produit p = h.getOneProduct(Integer.parseInt(id));
        nom.setText(p.getNom());
        prix.setText(String.valueOf(p.getPrix()));

        modi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Créer le produit avec les nouvelles valeurs
                Produit pr = new Produit(Integer.parseInt(id), nom.getText().toString(),
                        Double.parseDouble(prix.getText().toString()));
                h.updateProduct(pr);
                Intent i = new Intent(DetailProduit.this, listeProduit.class);
                startActivity(i);
            }
        });

        sup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                h.deleteProduct(Integer.parseInt(id));
                Intent i = new Intent(DetailProduit.this, listeProduit.class);
                startActivity(i);
            }
        });
    }
}