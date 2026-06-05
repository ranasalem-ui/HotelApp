package com.example.hotelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;


public class DetailsChambreActivity extends AppCompatActivity {

    private String nomChambre;
    private int prixParNuit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_chambre);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // ============================================================
        // RÉCUPÉRER les données de ReservationChambreActivity
        // ============================================================
        nomChambre = getIntent().getStringExtra("NOM_CHAMBRE");
        String prixAffiche = getIntent().getStringExtra("PRIX_AFFICHE");
        String prixNumStr = getIntent().getStringExtra("PRIX_NUMERIQUE");
        prixParNuit = Integer.parseInt(prixNumStr);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(nomChambre);
        }

        // Afficher le nom et le prix de la chambre
        TextView tvChambreChoisie = findViewById(R.id.tv_chambre_choisie);
        TextView tvPrixChambre = findViewById(R.id.tv_prix_chambre);
        tvChambreChoisie.setText(nomChambre);
        tvPrixChambre.setText(prixAffiche);

        // Récupérer les vues
        EditText etNomClient = findViewById(R.id.et_nom_client);
        EditText etTelephone = findViewById(R.id.et_telephone);
        EditText etCarteCreditView = findViewById(R.id.et_carte_credit);
        DatePicker dateArrivee = findViewById(R.id.date_arrivee);
        DatePicker dateDepart = findViewById(R.id.date_depart);
        TextView tvPrixTotal = findViewById(R.id.tv_prix_total);

        // === BOUTON CONFIRMER ===
        Button btnConfirmer = findViewById(R.id.btn_confirmer_chambre);
        btnConfirmer.setOnClickListener(v -> {

            // Vérifier le nom
            String nom = etNomClient.getText().toString().trim();
            if (nom.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer votre nom", Toast.LENGTH_SHORT).show();
                return;
            }

            // Vérifier le téléphone
            String telephone = etTelephone.getText().toString().trim();
            if (telephone.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer votre numéro de téléphone", Toast.LENGTH_SHORT).show();
                return;
            }
            if (telephone.replaceAll("[^0-9]", "").length() < 8) {
                Toast.makeText(this, "Numéro de téléphone invalide (min. 8 chiffres)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Vérifier la carte bancaire
            String carteCredit = etCarteCreditView.getText().toString().trim().replaceAll("\\s", "");
            if (carteCredit.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer votre numéro de carte bancaire", Toast.LENGTH_SHORT).show();
                return;
            }
            if (carteCredit.length() != 16 || !carteCredit.matches("[0-9]+")) {
                Toast.makeText(this, "Numéro de carte invalide (16 chiffres requis)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Récupérer les dates
            int jourArr = dateArrivee.getDayOfMonth();
            int moisArr = dateArrivee.getMonth() + 1;
            int anneeArr = dateArrivee.getYear();

            int jourDep = dateDepart.getDayOfMonth();
            int moisDep = dateDepart.getMonth() + 1;
            int anneeDep = dateDepart.getYear();

            String dateArrStr = jourArr + "/" + moisArr + "/" + anneeArr;
            String dateDepStr = jourDep + "/" + moisDep + "/" + anneeDep;

            // Calculer le nombre de nuits (calcul simple)
            int nbNuits = calculerNbNuits(
                    anneeArr, moisArr, jourArr,
                    anneeDep, moisDep, jourDep
            );

            if (nbNuits <= 0) {
                Toast.makeText(this, "La date de départ doit être après la date d'arrivée", Toast.LENGTH_LONG).show();
                return;
            }

            // Vérifier la disponibilité (la chambre familiale est toujours indisponible)
            if (nomChambre.contains("Familiale")) {
                Toast.makeText(this, "❌ Cette chambre n'est pas disponible pour les dates choisies.", Toast.LENGTH_LONG).show();
                return;
            }

            // Calculer le prix total
            int prixTotal = nbNuits * prixParNuit;

            // Mettre à jour l'affichage du prix total
            tvPrixTotal.setText("Prix total : " + prixTotal + " DT  (" + nbNuits + " nuit(s) × " + prixParNuit + " DT)");

            // Masquer le numéro de carte (garder seulement les 4 derniers chiffres)
            String carteMasquee = "**** **** **** " + carteCredit.substring(12);

            // Préparer les informations
            String dateReservation = "Arrivée: " + dateArrStr + " | Départ: " + dateDepStr;
            String details = nbNuits + " nuit(s)";

            // ============================================================
            // SAUVEGARDER dans SQLite
            // ============================================================
            DatabaseHelper db = new DatabaseHelper(this);
            boolean succes = db.ajouterReservation(
                    nom,
                    nomChambre,
                    dateReservation,
                    details,
                    prixTotal + " DT",
                    telephone,
                    carteMasquee
            );

            if (succes) {
                // Lancer la confirmation
                Intent intent = new Intent(DetailsChambreActivity.this, ConfirmationActivity.class);
                intent.putExtra("NOM", nom);
                intent.putExtra("TYPE", nomChambre);
                intent.putExtra("DATE", dateReservation);
                intent.putExtra("DETAILS", details);
                intent.putExtra("PRIX", prixTotal + " DT");
                intent.putExtra("TELEPHONE", telephone);
                intent.putExtra("CARTE", carteMasquee);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_SHORT).show();
            }
        });
    }


    private int calculerNbNuits(int anneeArr, int moisArr, int jourArr,
                                 int anneeDep, int moisDep, int jourDep) {
        // Conversion en "jours juliens" approximatifs pour comparaison
        long arrivee = anneeArr * 365L + moisArr * 30L + jourArr;
        long depart  = anneeDep * 365L + moisDep * 30L + jourDep;
        return (int)(depart - arrivee);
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
