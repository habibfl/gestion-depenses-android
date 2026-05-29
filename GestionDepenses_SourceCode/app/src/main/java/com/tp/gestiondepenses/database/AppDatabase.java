package com.tp.gestiondepenses.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.tp.gestiondepenses.model.Budget;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.model.Revenu;
import com.tp.gestiondepenses.model.Rubrique;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Categorie.class, Rubrique.class, Depense.class, Revenu.class, Budget.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract CategorieDao categorieDao();
    public abstract RubriqueDao rubriqueDao();
    public abstract DepenseDao depenseDao();
    public abstract RevenuDao revenuDao();
    public abstract BudgetDao budgetDao();

    private static volatile AppDatabase INSTANCE;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "gestion_depenses_db"
                            )
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    databaseWriteExecutor.execute(() -> {
                                        AppDatabase database = INSTANCE;
                                        CategorieDao dao = database.categorieDao();
                                        RubriqueDao rubriqueDao = database.rubriqueDao();

                                        Categorie c1 = new Categorie();
                                        c1.nom = "Alimentation";
                                        c1.couleur = "#FF6B6B";
                                        c1.estDefaut = true;
                                        long id1 = dao.insertCategorieReturnId(c1);

                                        Categorie c2 = new Categorie();
                                        c2.nom = "Transport";
                                        c2.couleur = "#4ECDC4";
                                        c2.estDefaut = true;
                                        long id2 = dao.insertCategorieReturnId(c2);

                                        Categorie c3 = new Categorie();
                                        c3.nom = "Logement";
                                        c3.couleur = "#45B7D1";
                                        c3.estDefaut = true;
                                        long id3 = dao.insertCategorieReturnId(c3);

                                        Categorie c4 = new Categorie();
                                        c4.nom = "Sante";
                                        c4.couleur = "#96CEB4";
                                        c4.estDefaut = true;
                                        long id4 = dao.insertCategorieReturnId(c4);

                                        Categorie c5 = new Categorie();
                                        c5.nom = "Education";
                                        c5.couleur = "#FFEAA7";
                                        c5.estDefaut = true;
                                        long id5 = dao.insertCategorieReturnId(c5);

                                        Categorie c6 = new Categorie();
                                        c6.nom = "Loisirs";
                                        c6.couleur = "#DDA0DD";
                                        c6.estDefaut = true;
                                        long id6 = dao.insertCategorieReturnId(c6);

                                        Categorie c7 = new Categorie();
                                        c7.nom = "Habillement";
                                        c7.couleur = "#F0A500";
                                        c7.estDefaut = true;
                                        long id7 = dao.insertCategorieReturnId(c7);

                                        Categorie c8 = new Categorie();
                                        c8.nom = "Autre";
                                        c8.couleur = "#B0B0B0";
                                        c8.estDefaut = true;
                                        long id8 = dao.insertCategorieReturnId(c8);

                                        String[][] rubriques = {
                                                {"Restaurant", "Marche", "Epicerie", "Fast-food"},
                                                {"Taxi", "Bus", "Carburant", "Parking"},
                                                {"Loyer", "Electricite", "Eau", "Internet"},
                                                {"Pharmacie", "Consultation", "Hopital"},
                                                {"Frais scolaires", "Fournitures", "Livres"},
                                                {"Divertissement", "Sport", "Voyage"},
                                                {"Vetements", "Chaussures", "Accessoires"},
                                                {"Divers"}
                                        };

                                        long[] ids = {id1, id2, id3, id4, id5, id6, id7, id8};

                                        for (int i = 0; i < ids.length; i++) {
                                            for (String nom : rubriques[i]) {
                                                Rubrique r = new Rubrique();
                                                r.categorieId = (int) ids[i];
                                                r.nom = nom;
                                                rubriqueDao.insertRubrique(r);
                                            }
                                        }
                                    });
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}