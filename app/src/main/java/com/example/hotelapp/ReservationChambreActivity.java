package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ReservationChambreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation_chambre);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Choisir une Chambre");
        }

        //CHAMBRE SIMPLE
        Button btnSimple = findViewById(R.id.btn_chambre_simple);
        btnSimple.setOnClickListener(v -> {
            lancerDetailsChambre("🛏️ Chambre Simple", "80 DT / nuit", "80");
        });

        // CHAMBRE DOUBLE
        Button btnDouble = findViewById(R.id.btn_chambre_double);
        btnDouble.setOnClickListener(v -> {
            lancerDetailsChambre("🛏️🛏️ Chambre Double", "130 DT / nuit", "130");
        });

        // === SUITE AVEC BALCON ===
        Button btnSuite = findViewById(R.id.btn_chambre_suite);
        btnSuite.setOnClickListener(v -> {
            lancerDetailsChambre("🌅 Suite avec Balcon", "220 DT / nuit", "220");
        });
        // === CHAMBRE FAMILIALE (désacti
        Button btnFamiliale = findViewById(R.id.btn_chambre_familiale);
    }

    private void lancerDetailsChambre(String nomChambre, String prixAffiche, String prixNumerique) {
        Intent intent = new Intent(ReservationChambreActivity.this, DetailsChambreActivity.class);
        intent.putExtra("NOM_CHAMBRE", nomChambre);
        intent.putExtra("PRIX_AFFICHE", prixAffiche);
        intent.putExtra("PRIX_NUMERIQUE", prixNumerique);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) { finish(); return true; }
        if (id == R.id.menu_a_propos) { startActivity(new Intent(this, AProposActivity.class)); return true; }
        if (id == R.id.menu_reservations) { startActivity(new Intent(this, MesReservationsActivity.class)); return true; }
        if (id == R.id.menu_quitter) {
            new AlertDialog.Builder(this).setTitle("Quitter")
                    .setMessage("Voulez-vous vraiment quitter ?")
                    .setPositiveButton("Oui", (d, w) -> finishAffinity())
                    .setNegativeButton("Non", null).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
