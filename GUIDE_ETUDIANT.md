# 📱 Guide Complet – Application Hôtel Luxe
## TP Développement d'Applications Mobiles – LSIM2

---

## 🗂️ STRUCTURE DU PROJET

```
HotelApp/
├── app/
│   └── src/main/
│       ├── AndroidManifest.xml          ← Déclare toutes les activités
│       ├── java/com/example/hotelapp/
│       │   ├── DatabaseHelper.java      ← Gestion SQLite (BDD)
│       │   ├── MainActivity.java        ← Activité 1 : Accueil
│       │   ├── ChoixTypeActivity.java   ← Activité 2 : Choix du type
│       │   ├── ReservationRepasActivity.java  ← Activité 3 : Repas
│       │   ├── ReservationChambreActivity.java ← Activité 4 : Chambres
│       │   ├── DetailsChambreActivity.java ← Activité 5 : Détails chambre
│       │   ├── ConfirmationActivity.java  ← Activité 6 : Confirmation
│       │   ├── MesReservationsActivity.java ← Activité 7 : Liste BDD
│       │   └── AProposActivity.java     ← Activité 8 : À propos
│       └── res/
│           ├── layout/                  ← Tous les fichiers XML d'interface
│           ├── values/colors.xml        ← Couleurs (marron → beige → blanc)
│           ├── values/strings.xml       ← Textes de l'app
│           ├── values/styles.xml        ← Styles (thème, boutons)
│           └── menu/menu_principal.xml  ← Menu ActionBar
```

---

## 📥 ÉTAPE 1 : IMPORTER LE PROJET DANS ANDROID STUDIO

1. Ouvrez **Android Studio**
2. Cliquez sur **"Open"** (ou File → Open)
3. Naviguez jusqu'au dossier **HotelApp** que vous avez téléchargé
4. Cliquez **OK**
5. Attendez que Gradle se synchronise (barre de progression en bas)
6. Si Android Studio demande de mettre à jour Gradle → cliquez **"Update"**

---

## ▶️ ÉTAPE 2 : LANCER L'APPLICATION

### Option A : Sur émulateur (recommandé si vous n'avez pas de téléphone Android)
1. Dans Android Studio → **Tools → AVD Manager**
2. Cliquez **"Create Virtual Device"**
3. Choisissez un téléphone (ex: Pixel 4) → Next
4. Choisissez **API 30** → Next → Finish
5. Cliquez ▶️ **Run** (bouton vert) ou **Shift+F10**

### Option B : Sur votre téléphone Android
1. Sur votre téléphone → Paramètres → À propos → tapez 7 fois sur "Numéro de build"
2. Paramètres → Options développeur → Activez "Débogage USB"
3. Branchez votre téléphone avec un câble USB
4. Dans Android Studio → cliquez ▶️ **Run**

---

## 🎯 COMMENT FONCTIONNE L'APPLICATION

### Navigation entre les 8 activités :
```
Activité 1 (Accueil)
    ↓ Intent explicite
Activité 2 (Choix type)
    ↓ Intent explicite + putExtra(type de repas)
Activité 3 (Réservation Repas)  OU  Activité 4 (Réservation Chambre)
                                          ↓ Intent + putExtra(nom chambre, prix)
                                     Activité 5 (Détails Chambre)
    ↓ Sauvegarde dans SQLite + Intent + putExtra(recap)
Activité 6 (Confirmation)
    ↓ Intent
Activité 7 (Mes Réservations) ← lit depuis SQLite
```

---

## 💡 POINTS IMPORTANTS À EXPLIQUER AU PROF

### 1. Les Intents Explicites
```java
// Pour passer d'une activité à une autre :
Intent intent = new Intent(MainActivity.this, ChoixTypeActivity.class);
startActivity(intent);

// Pour envoyer des données :
intent.putExtra("TYPE_REPAS", "Petit-déjeuner");

// Pour recevoir les données dans l'activité suivante :
String typeRepas = getIntent().getStringExtra("TYPE_REPAS");
```

### 2. Le Menu ActionBar
```java
// Dans chaque activité, on met ces 2 méthodes :

// onCreateOptionsMenu() : crée le menu depuis le fichier XML
@Override
public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.menu_principal, menu);
    return true;
}

// onOptionsItemSelected() : gère les clics sur les items du menu
@Override
public boolean onOptionsItemSelected(MenuItem item) {
    if (item.getItemId() == R.id.menu_quitter) {
        finish(); // ferme l'application
    }
    return true;
}
```

### 3. La Base de Données SQLite
```java
// DatabaseHelper hérite de SQLiteOpenHelper
// onCreate() est appelée une fois pour créer la table :
String createTable = "CREATE TABLE reservation (id INTEGER PRIMARY KEY, nom TEXT, ...)";
db.execSQL(createTable);

// Pour insérer une réservation :
ContentValues values = new ContentValues();
values.put("nom", "Mohamed");
db.insert("reservation", null, values);

// Pour lire toutes les réservations :
Cursor cursor = db.rawQuery("SELECT * FROM reservation", null);
while (cursor.moveToNext()) {
    String nom = cursor.getString(1); // colonne 1 = nom
}
```

### 4. Le DatePicker
```java
// Dans le layout XML : <DatePicker android:id="@+id/date_picker" ... />
// Dans le code Java :
DatePicker datePicker = findViewById(R.id.date_picker);
int jour = datePicker.getDayOfMonth();
int mois = datePicker.getMonth() + 1; // +1 car les mois commencent à 0 !
int annee = datePicker.getYear();
```

### 5. Le NumberPicker (nombre de personnes)
```java
NumberPicker picker = findViewById(R.id.number_picker_personnes);
picker.setMinValue(1);   // minimum
picker.setMaxValue(10);  // maximum
picker.setValue(1);      // valeur par défaut
int valeur = picker.getValue(); // lire la valeur choisie
```

### 6. Le ListView avec Adapter personnalisé
```java
// Un Adapter = le lien entre les données et l'affichage
// Pour chaque item de la liste, getView() est appelée
// Elle "gonfle" (inflate) le layout item_reservation.xml
@Override
public View getView(int position, View convertView, ViewGroup parent) {
    convertView = inflater.inflate(R.layout.item_reservation, parent, false);
    // Remplir les TextViews avec les données...
    return convertView;
}
```

---

## 🎨 LES COULEURS (Dégradé Marron → Beige → Blanc)

| Couleur | Code HEX | Utilisation |
|---------|----------|-------------|
| Marron foncé | #5D3A1A | Textes titres, fond ActionBar |
| Marron | #8B5E3C | Boutons principaux |
| Marron clair | #A0785A | Boutons secondaires |
| Beige foncé | #C8A882 | Séparateurs, accents |
| Beige | #D9C3A9 | Fonds de cartes |
| Beige clair | #EDE0D0 | Fonds de sections |
| Blanc cassé | #FAF6F1 | Fond principal des écrans |

---

## ❓ QUESTIONS FRÉQUENTES DU PROF

**Q: Pourquoi utiliser SQLite et pas juste des variables ?**
R: Les variables sont perdues quand l'app se ferme. SQLite sauvegarde les données sur le téléphone de façon permanente.

**Q: Quelle est la différence entre Intent explicite et implicite ?**
R: Explicite = on dit exactement quelle activité lancer (Intent(this, AutreActivity.class)). Implicite = on dit quelle action faire sans spécifier qui (ex: ouvrir une URL dans n'importe quel navigateur).

**Q: Pourquoi mois + 1 dans le DatePicker ?**
R: Android numérote les mois de 0 (janvier) à 11 (décembre). On ajoute +1 pour avoir des mois "normaux" de 1 à 12.

**Q: Que fait finish() ?**
R: finish() ferme l'activité courante et retourne à l'activité précédente (comme le bouton retour du téléphone).

**Q: Qu'est-ce que putExtra() et getStringExtra() ?**
R: C'est comme envoyer un paquet entre les activités. putExtra() = mettre quelque chose dans le paquet. getStringExtra() = sortir quelque chose du paquet.

---

## ✅ CHECKLIST AVANT L'EXAMEN

- [ ] L'app se lance sans erreur
- [ ] Le menu ActionBar fonctionne (À Propos, Quitter)
- [ ] La réservation repas fonctionne (DatePicker, NumberPicker)
- [ ] La réservation chambre fonctionne (2 DatePickers, calcul prix)
- [ ] La confirmation affiche le bon récapitulatif
- [ ] "Mes Réservations" affiche les données de la BDD SQLite
- [ ] Je sais expliquer : Intent, putExtra, SQLite, DatePicker, Menu
