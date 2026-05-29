package com.tp.gestiondepenses.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.model.Rubrique;
import com.tp.gestiondepenses.utils.Constants;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.CategorieViewModel;
import com.tp.gestiondepenses.viewmodel.DepenseViewModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class FormDepenseActivity extends AppCompatActivity {

    private TextInputEditText etMontant, etDate, etDescription;
    private TextInputLayout layoutMontant, layoutDate;
    private Spinner spinnerCategorie, spinnerRubrique, spinnerMoyenPaiement;
    private DepenseViewModel depenseViewModel;
    private CategorieViewModel categorieViewModel;
    private List<Categorie> categories = new ArrayList<>();
    private List<Rubrique> rubriques = new ArrayList<>();
    private Calendar dateSelectionnee = Calendar.getInstance();
    private int depenseId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_depense);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etMontant = findViewById(R.id.etMontant);
        etDate = findViewById(R.id.etDate);
        etDescription = findViewById(R.id.etDescription);
        layoutMontant = findViewById(R.id.layoutMontant);
        layoutDate = findViewById(R.id.layoutDate);
        spinnerCategorie = findViewById(R.id.spinnerCategorie);
        spinnerRubrique = findViewById(R.id.spinnerRubrique);
        spinnerMoyenPaiement = findViewById(R.id.spinnerMoyenPaiement);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);

        depenseViewModel = new ViewModelProvider(this).get(DepenseViewModel.class);
        categorieViewModel = new ViewModelProvider(this).get(CategorieViewModel.class);

        ArrayAdapter<String> moyenAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, Constants.MOYENS_PAIEMENT);
        moyenAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerMoyenPaiement.setAdapter(moyenAdapter);

        etDate.setText(DateUtils.formatDate(dateSelectionnee.getTimeInMillis()));

        etDate.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, day) -> {
                dateSelectionnee.set(year, month, day);
                etDate.setText(DateUtils.formatDate(dateSelectionnee.getTimeInMillis()));
            },
                    dateSelectionnee.get(Calendar.YEAR),
                    dateSelectionnee.get(Calendar.MONTH),
                    dateSelectionnee.get(Calendar.DAY_OF_MONTH)).show();
        });

        categorieViewModel.getAllCategories().observe(this, cats -> {
            if (cats != null) {
                categories = cats;
                List<String> noms = new ArrayList<>();
                for (Categorie c : cats) noms.add(c.nom);
                ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, noms);
                catAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                spinnerCategorie.setAdapter(catAdapter);

                if (depenseId != -1) {
                    int catId = getIntent().getIntExtra("categorie_id", 0);
                    for (int i = 0; i < categories.size(); i++) {
                        if (categories.get(i).id == catId) {
                            spinnerCategorie.setSelection(i);
                            break;
                        }
                    }
                }
            }
        });

        categorieViewModel.getAllRubriques().observe(this, rubs -> {
            if (rubs != null) {
                rubriques = rubs;
                List<String> noms = new ArrayList<>();
                noms.add("Aucune");
                for (Rubrique r : rubs) noms.add(r.nom);
                ArrayAdapter<String> rubAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, noms);
                rubAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                spinnerRubrique.setAdapter(rubAdapter);
            }
        });

        depenseId = getIntent().getIntExtra("depense_id", -1);
        if (depenseId != -1) {
            setTitle("Modifier la dépense");
            etMontant.setText(String.valueOf(getIntent().getDoubleExtra("montant", 0)));
            etDescription.setText(getIntent().getStringExtra("description"));
            dateSelectionnee.setTimeInMillis(getIntent().getLongExtra("date", System.currentTimeMillis()));
            etDate.setText(DateUtils.formatDate(dateSelectionnee.getTimeInMillis()));
        } else {
            setTitle("Nouvelle dépense");
        }

        btnEnregistrer.setOnClickListener(v -> enregistrer());
    }

    private void enregistrer() {
        String montantStr = etMontant.getText() != null ? etMontant.getText().toString().trim() : "";

        if (montantStr.isEmpty()) {
            layoutMontant.setError(getString(R.string.erreur_montant));
            return;
        }

        double montant = Double.parseDouble(montantStr);
        if (montant <= 0) {
            layoutMontant.setError(getString(R.string.erreur_montant));
            return;
        }

        if (dateSelectionnee.getTimeInMillis() > System.currentTimeMillis()) {
            layoutDate.setError(getString(R.string.erreur_date_future));
            return;
        }

        layoutMontant.setError(null);
        layoutDate.setError(null);

        Depense depense = new Depense();
        depense.montant = montant;
        depense.date = dateSelectionnee.getTimeInMillis();
        depense.description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
        depense.moyenPaiement = Constants.MOYENS_PAIEMENT[spinnerMoyenPaiement.getSelectedItemPosition()];
        depense.createdAt = System.currentTimeMillis();

        if (!categories.isEmpty()) {
            depense.categorieId = categories.get(spinnerCategorie.getSelectedItemPosition()).id;
        }

        if (spinnerRubrique.getSelectedItemPosition() > 0 && !rubriques.isEmpty()) {
            depense.rubriqueId = rubriques.get(spinnerRubrique.getSelectedItemPosition() - 1).id;
        }

        if (depenseId != -1) {
            depense.id = depenseId;
            depenseViewModel.updateDepense(depense);
        } else {
            depenseViewModel.insertDepense(depense);
        }

        Toast.makeText(this, getString(R.string.depense_sauvegardee), Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}