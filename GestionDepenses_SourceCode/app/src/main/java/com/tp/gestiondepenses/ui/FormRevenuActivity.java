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
import com.tp.gestiondepenses.model.Revenu;
import com.tp.gestiondepenses.utils.Constants;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.RevenuViewModel;

import java.util.Calendar;

public class FormRevenuActivity extends AppCompatActivity {

    private TextInputEditText etMontant, etDate, etDescription;
    private TextInputLayout layoutMontant, layoutDate;
    private Spinner spinnerSource;
    private RevenuViewModel revenuViewModel;
    private Calendar dateSelectionnee = Calendar.getInstance();
    private int revenuId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_revenu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etMontant = findViewById(R.id.etMontant);
        etDate = findViewById(R.id.etDate);
        etDescription = findViewById(R.id.etDescription);
        layoutMontant = findViewById(R.id.layoutMontant);
        layoutDate = findViewById(R.id.layoutDate);
        spinnerSource = findViewById(R.id.spinnerSource);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);

        revenuViewModel = new ViewModelProvider(this).get(RevenuViewModel.class);

        ArrayAdapter<String> sourceAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, Constants.SOURCES_REVENU);
        sourceAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerSource.setAdapter(sourceAdapter);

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

        revenuId = getIntent().getIntExtra("revenu_id", -1);
        if (revenuId != -1) {
            setTitle("Modifier le revenu");
            etMontant.setText(String.valueOf(getIntent().getDoubleExtra("montant", 0)));
            etDescription.setText(getIntent().getStringExtra("description"));
            dateSelectionnee.setTimeInMillis(getIntent().getLongExtra("date", System.currentTimeMillis()));
            etDate.setText(DateUtils.formatDate(dateSelectionnee.getTimeInMillis()));
            String source = getIntent().getStringExtra("source");
            for (int i = 0; i < Constants.SOURCES_REVENU.length; i++) {
                if (Constants.SOURCES_REVENU[i].equals(source)) {
                    spinnerSource.setSelection(i);
                    break;
                }
            }
        } else {
            setTitle("Nouveau revenu");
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

        Revenu revenu = new Revenu();
        revenu.montant = montant;
        revenu.source = Constants.SOURCES_REVENU[spinnerSource.getSelectedItemPosition()];
        revenu.date = dateSelectionnee.getTimeInMillis();
        revenu.description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
        revenu.createdAt = System.currentTimeMillis();

        if (revenuId != -1) {
            revenu.id = revenuId;
            revenuViewModel.updateRevenu(revenu);
        } else {
            revenuViewModel.insertRevenu(revenu);
        }

        Toast.makeText(this, getString(R.string.revenu_sauvegarde), Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}