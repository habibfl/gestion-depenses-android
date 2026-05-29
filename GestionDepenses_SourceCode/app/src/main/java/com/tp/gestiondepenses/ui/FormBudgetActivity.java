package com.tp.gestiondepenses.ui;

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
import com.tp.gestiondepenses.model.Budget;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.utils.Constants;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.BudgetViewModel;
import com.tp.gestiondepenses.viewmodel.CategorieViewModel;

import java.util.ArrayList;
import java.util.List;

public class FormBudgetActivity extends AppCompatActivity {

    private TextInputEditText etPlafond;
    private TextInputLayout layoutPlafond;
    private Spinner spinnerCategorie;
    private BudgetViewModel budgetViewModel;
    private CategorieViewModel categorieViewModel;
    private List<Categorie> categories = new ArrayList<>();
    private int budgetId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_budget);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etPlafond = findViewById(R.id.etPlafond);
        layoutPlafond = findViewById(R.id.layoutPlafond);
        spinnerCategorie = findViewById(R.id.spinnerCategorie);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);

        budgetViewModel = new ViewModelProvider(this).get(BudgetViewModel.class);
        categorieViewModel = new ViewModelProvider(this).get(CategorieViewModel.class);

        List<String> nomsCategories = new ArrayList<>();
        nomsCategories.add("Budget global");

        categorieViewModel.getAllCategories().observe(this, cats -> {
            if (cats != null) {
                categories = cats;
                nomsCategories.clear();
                nomsCategories.add("Budget global");
                for (Categorie c : cats) nomsCategories.add(c.nom);
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, nomsCategories);
                adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                spinnerCategorie.setAdapter(adapter);

                budgetId = getIntent().getIntExtra("budget_id", -1);
                if (budgetId != -1) {
                    setTitle("Modifier le budget");
                    etPlafond.setText(String.valueOf(getIntent().getDoubleExtra("montant_plafond", 0)));
                    int catId = getIntent().getIntExtra("categorie_id", -1);
                    if (catId == -1) {
                        spinnerCategorie.setSelection(0);
                    } else {
                        for (int i = 0; i < categories.size(); i++) {
                            if (categories.get(i).id == catId) {
                                spinnerCategorie.setSelection(i + 1);
                                break;
                            }
                        }
                    }
                } else {
                    setTitle("Nouveau budget");
                }
            }
        });

        btnEnregistrer.setOnClickListener(v -> enregistrer());
    }

    private void enregistrer() {
        String plafondStr = etPlafond.getText() != null ? etPlafond.getText().toString().trim() : "";

        if (plafondStr.isEmpty()) {
            layoutPlafond.setError(getString(R.string.erreur_montant));
            return;
        }

        double plafond = Double.parseDouble(plafondStr);
        if (plafond <= 0) {
            layoutPlafond.setError(getString(R.string.erreur_montant));
            return;
        }

        layoutPlafond.setError(null);

        Budget budget = new Budget();
        budget.montantPlafond = plafond;
        budget.periode = Constants.PERIODE_MENSUEL;
        budget.mois = DateUtils.getMoisInt();
        budget.annee = DateUtils.getAnneeInt();

        int position = spinnerCategorie.getSelectedItemPosition();
        if (position == 0) {
            budget.categorieId = null;
        } else {
            budget.categorieId = categories.get(position - 1).id;
        }

        if (budgetId != -1) {
            budget.id = budgetId;
            budgetViewModel.updateBudget(budget);
        } else {
            budgetViewModel.insertBudget(budget);
        }

        Toast.makeText(this, getString(R.string.budget_sauvegarde), Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}