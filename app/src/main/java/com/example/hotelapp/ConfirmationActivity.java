package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Confirmation");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Récupérer les informations
        String nom       = getIntent().getStringExtra("NOM");
        String type      = getIntent().getStringExtra("TYPE");
        String date      = getIntent().getStringExtra("DATE");
        String details   = getIntent().getStringExtra("DETAILS");
        String prix      = getIntent().getStringExtra("PRIX");
        String telephone = getIntent().getStringExtra("TELEPHONE");
        String carte     = getIntent().getStringExtra("CARTE");

        // Récupérer les vues
        TextView tvNom     = findViewById(R.id.tv_recap_nom);
        TextView tvType    = findViewById(R.id.tv_recap_type);
        TextView tvDate    = findViewById(R.id.tv_recap_date);
        TextView tvDetails = findViewById(R.id.tv_recap_details);
        TextView tvPrix    = findViewById(R.id.tv_recap_prix);
        TextView tvTel     = findViewById(R.id.tv_recap_telephone);
        TextView tvCarte   = findViewById(R.id.tv_recap_carte);

        // Remplir les textes
        tvNom.setText(" Nom : " + (nom != null ? nom : "---"));
        tvType.setText("Type : " + (type != null ? type : "---"));
        tvDate.setText("Date : " + (date != null ? date : "---"));
        tvDetails.setText("Détails : " + (details != null ? details : "---"));
        tvPrix.setText("Prix total : " + (prix != null ? prix : "---"));

        // Masquer le téléphone et la carte s'ils ne sont pas fournis (cas des repas)
        if (telephone == null || telephone.isEmpty()) {
            tvTel.setVisibility(View.GONE);
        } else {
            tvTel.setVisibility(View.VISIBLE);
            tvTel.setText("Téléphone : " + telephone);
        }

        if (carte == null || carte.isEmpty()) {
            tvCarte.setVisibility(View.GONE);
        } else {
            tvCarte.setVisibility(View.VISIBLE);
            tvCarte.setText(" Carte : " + carte);
        }

        // Boutons
        Button btnRetour = findViewById(R.id.btn_retour_accueil);
        btnRetour.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        Button btnVoirReservations = findViewById(R.id.btn_voir_reservations);
        btnVoirReservations.setOnClickListener(v -> {
            startActivity(new Intent(this, MesReservationsActivity.class));
        });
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
