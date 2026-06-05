package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ChoixTypeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choix_type);

        // bouton retour
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Type de Réservation");
        }

        //BOUTON Petit-déjeuner
        Button btnPetitDej = findViewById(R.id.btn_petit_dejeuner);
        btnPetitDej.setOnClickListener(v -> {
            lancerReservationRepas("Petit-déjeuner", "07h00 - 10h00", "15");
        });

        // BOUTON Déjeuner
        Button btnDejeuner = findViewById(R.id.btn_dejeuner);
        btnDejeuner.setOnClickListener(v -> {
            lancerReservationRepas("Déjeuner", "12h00 - 14h30", "25");
        });

        // === BOUTON Dîner ===
        Button btnDiner = findViewById(R.id.btn_diner);
        btnDiner.setOnClickListener(v -> {
            lancerReservationRepas("Dîner", "19h00 - 22h00", "35");
        });

        //BOUTON Repas Complet
        Button btnRepasComplet = findViewById(R.id.btn_repas_complet);
        btnRepasComplet.setOnClickListener(v -> {
            lancerReservationRepas("Repas Complet", "3 repas par jour", "60");
        });

        // BOUTON Chambre
        Button btnChambre = findViewById(R.id.btn_chambre);
        btnChambre.setOnClickListener(v -> {
            // Intent explicite vers l'activité des chambres
            Intent intent = new Intent(ChoixTypeActivity.this, ReservationChambreActivity.class);
            startActivity(intent);
        });
    }

    private void lancerReservationRepas(String typeRepas, String heure, String prixParPers) {
        Intent intent = new Intent(ChoixTypeActivity.this, ReservationRepasActivity.class);
        // On envoie 3 informations à la prochaine activité
        intent.putExtra("TYPE_REPAS", typeRepas);
        intent.putExtra("HEURE_REPAS", heure);
        intent.putExtra("PRIX_REPAS", prixParPers);
        startActivity(intent);
    }

    // Menu ActionBar (même menu que MainActivity)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_a_propos) {
            startActivity(new Intent(this, AProposActivity.class));
            return true;
        } else if (id == R.id.menu_reservations) {
            startActivity(new Intent(this, MesReservationsActivity.class));
            return true;
        } else if (id == R.id.menu_quitter) {
            new AlertDialog.Builder(this)
                    .setTitle("Quitter")
                    .setMessage("Voulez-vous vraiment quitter ?")
                    .setPositiveButton("Oui", (d, w) -> finishAffinity())
                    .setNegativeButton("Non", null).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
