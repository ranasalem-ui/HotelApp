package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ReservationRepasActivity extends AppCompatActivity {

    // Variables pour stocker les données reçues de l'activité précédente
    private String typeRepas;
    private String prixParPersonne;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation_repas);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // ============================================================
        // RÉCUPÉRER les données envoyées par ChoixTypeActivity
        // ============================================================
        typeRepas = getIntent().getStringExtra("TYPE_REPAS");
        String heureRepas = getIntent().getStringExtra("HEURE_REPAS");
        prixParPersonne = getIntent().getStringExtra("PRIX_REPAS");

        // Afficher le titre et l'heure du repas
        TextView tvTitre = findViewById(R.id.tv_titre_repas);
        TextView tvHeure = findViewById(R.id.tv_heure_repas);

        tvTitre.setText("Réservation : " + typeRepas);
        tvHeure.setText("Heure : " + heureRepas + "   |   " + prixParPersonne + " DT / personne");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(typeRepas);
        }

        // Récupérer les vues
        EditText etNom = findViewById(R.id.et_nom);
        DatePicker datePicker = findViewById(R.id.date_picker);

        // === CONFIGURATION du NumberPicker (1 à 10 personnes) ===
        NumberPicker numberPickerPersonnes = findViewById(R.id.number_picker_personnes);
        numberPickerPersonnes.setMinValue(1);  // minimum 1 personne
        numberPickerPersonnes.setMaxValue(10); // maximum 10 personnes
        numberPickerPersonnes.setValue(1);     // valeur par défaut = 1

        // === BOUTON CONFIRMER ===
        Button btnConfirmer = findViewById(R.id.btn_confirmer_repas);
        btnConfirmer.setOnClickListener(v -> {

            // Vérifier que le nom est rempli
            String nom = etNom.getText().toString().trim();
            if (nom.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer votre nom", Toast.LENGTH_SHORT).show();
                return;
            }

            // Récupérer la date choisie dans le DatePicker
            int jour = datePicker.getDayOfMonth();
            int mois = datePicker.getMonth() + 1; // +1 car les mois commencent à 0
            int annee = datePicker.getYear();
            String dateChoisie = jour + "/" + mois + "/" + annee;

            // Récupérer le nombre de personnes
            int nbPersonnes = numberPickerPersonnes.getValue();

            // Calculer le prix total
            int prixTotal = nbPersonnes * Integer.parseInt(prixParPersonne);

            // Préparer les détails
            String details = nbPersonnes + " personne(s)";

            // ============================================================
            // SAUVEGARDER dans la base de données SQLite
            // ============================================================
            DatabaseHelper db = new DatabaseHelper(this);
            // On passe des chaînes vides pour le téléphone et la carte car non collectés ici
            boolean succes = db.ajouterReservation(
                    nom,
                    " " + typeRepas,
                    dateChoisie,
                    details,
                    prixTotal + " DT",
                    "",
                    ""
            );

            if (succes) {
                // Aller vers la confirmation avec les informations
                Intent intent = new Intent(ReservationRepasActivity.this, ConfirmationActivity.class);
                intent.putExtra("NOM", nom);
                intent.putExtra("TYPE", "" + typeRepas);
                intent.putExtra("DATE", dateChoisie);
                intent.putExtra("DETAILS", details);
                intent.putExtra("PRIX", prixTotal + " DT");
                startActivity(intent);
            } else {
                Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_SHORT).show();
            }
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
