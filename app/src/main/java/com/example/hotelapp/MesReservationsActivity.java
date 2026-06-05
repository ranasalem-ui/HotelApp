package com.example.hotelapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MesReservationsActivity extends AppCompatActivity {

    private ListView listView;
    private TextView tvVide;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mes_reservations);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Mes Réservations");
        }

        // Récupérer les vues
        listView = findViewById(R.id.listview_reservations);
        tvVide = findViewById(R.id.tv_vide);

        // Créer l'instance de la base de données
        db = new DatabaseHelper(this);
        chargerReservations();

        // === BOUTON : Supprimer toutes les réservations ===
        Button btnSupprimerTout = findViewById(R.id.btn_supprimer_tout);
        btnSupprimerTout.setOnClickListener(v -> {
            // Demander confirmation avant de supprimer
            new AlertDialog.Builder(this)
                    .setTitle("Supprimer tout")
                    .setMessage("Voulez-vous vraiment supprimer toutes les réservations ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        db.supprimerTout();
                        chargerReservations(); // recharger la liste
                        Toast.makeText(this, "Toutes les réservations supprimées", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });
    }
    private void chargerReservations() {
        // Récupérer toutes les réservations depuis SQLite
        List<String[]> reservations = db.getToutesReservations();

        if (reservations.isEmpty()) {
            // Si la liste est vide, afficher le message "aucune réservation"
            listView.setVisibility(View.GONE);
            tvVide.setVisibility(View.VISIBLE);
        } else {
            // Sinon, afficher la liste
            listView.setVisibility(View.VISIBLE);
            tvVide.setVisibility(View.GONE);

            // Créer l'Adapter personnalisé et l'assigner au ListView
            ReservationAdapter adapter = new ReservationAdapter(this, reservations);
            listView.setAdapter(adapter);
        }
    }

    class ReservationAdapter extends ArrayAdapter<String[]> {

        private List<String[]> data;

        public ReservationAdapter(Context context, List<String[]> data) {
            super(context, R.layout.item_reservation, data);
            this.data = data;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // Gonfler (inflate) le layout item_reservation.xml pour chaque ligne
            if (convertView == null) {
                LayoutInflater inflater = LayoutInflater.from(getContext());
                convertView = inflater.inflate(R.layout.item_reservation, parent, false);
            }

            // Récupérer les données de cet item
            // data.get(position) = String[] { id, nom, type, date, details, prix }
            String[] reservation = data.get(position);

            // Remplir les TextViews de l'item
            TextView tvType  = convertView.findViewById(R.id.tv_item_type);
            TextView tvNom   = convertView.findViewById(R.id.tv_item_nom);
            TextView tvDate  = convertView.findViewById(R.id.tv_item_date);
            TextView tvPrix  = convertView.findViewById(R.id.tv_item_prix);

            tvType.setText(reservation[2]);  // type
            tvNom.setText("👤 " + reservation[1]);   // nom
            tvDate.setText("📅 " + reservation[3]);  // date
            tvPrix.setText(reservation[5]);  // prix

            return convertView;
        }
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
        if (id == R.id.menu_reservations) { return true; } // déjà sur cette page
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
