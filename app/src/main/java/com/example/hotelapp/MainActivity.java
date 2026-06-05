package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // On associe le layout XML

        // === BOUTON 1
        Button btnReserver = findViewById(R.id.btn_reserver);
        btnReserver.setOnClickListener(v -> {
            // Intent EXPLICITE : on sait exactement quelle activité lancer
            Intent intent = new Intent(MainActivity.this, ChoixTypeActivity.class);
            startActivity(intent);
        });

        // === BOUTON 2
        Button btnMesReservations = findViewById(R.id.btn_mes_reservations);
        btnMesReservations.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MesReservationsActivity.class);
            startActivity(intent);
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

        if (id == R.id.menu_reservations) {
            // Aller vers Mes Réservations
            Intent intent = new Intent(MainActivity.this, MesReservationsActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.menu_a_propos) {
            // Aller vers À Propos
            Intent intent = new Intent(MainActivity.this, AProposActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.menu_quitter) {
            // Afficher une boîte de dialogue de confirmation avant de quitter
            new AlertDialog.Builder(this)
                    .setTitle("Quitter")
                    .setMessage("Voulez-vous vraiment quitter l'application ?")
                    .setPositiveButton("Oui", (dialog, which) -> finish()) // finish() = fermer l'activité
                    .setNegativeButton("Non", null)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
