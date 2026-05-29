package com.tp.gestiondepenses.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.adapter.DepenseAdapter;
import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.DepenseViewModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class DepensesFragment extends Fragment {

    private RecyclerView recyclerDepenses;
    private TextView tvAucuneDepense;
    private DepenseAdapter adapter;
    private DepenseViewModel depenseViewModel;
    private List<Depense> toutesDepenses = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_depenses, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerDepenses = view.findViewById(R.id.recyclerDepenses);
        tvAucuneDepense = view.findViewById(R.id.tvAucuneDepense);
        FloatingActionButton fab = view.findViewById(R.id.fabAjouterDepense);

        adapter = new DepenseAdapter();
        recyclerDepenses.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerDepenses.setAdapter(adapter);

        depenseViewModel = new ViewModelProvider(this).get(DepenseViewModel.class);

        depenseViewModel.getAllDepenses().observe(getViewLifecycleOwner(), depenses -> {
            toutesDepenses = depenses != null ? depenses : new ArrayList<>();
            afficherDepenses(toutesDepenses);
        });

        adapter.setListener(new DepenseAdapter.OnDepenseClickListener() {
            @Override
            public void onDepenseClick(Depense depense) {
                Intent intent = new Intent(getContext(), FormDepenseActivity.class);
                intent.putExtra("depense_id", depense.id);
                intent.putExtra("montant", depense.montant);
                intent.putExtra("categorie_id", depense.categorieId);
                intent.putExtra("description", depense.description);
                intent.putExtra("date", depense.date);
                intent.putExtra("moyen_paiement", depense.moyenPaiement);
                startActivity(intent);
            }

            @Override
            public void onDepenseLongClick(Depense depense) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer")
                        .setMessage(getString(R.string.confirmation_suppression))
                        .setPositiveButton(getString(R.string.confirmer), (dialog, which) -> {
                            depenseViewModel.deleteDepense(depense);
                            Snackbar.make(view, getString(R.string.element_supprime), Snackbar.LENGTH_SHORT).show();
                        })
                        .setNegativeButton(getString(R.string.annuler), null)
                        .show();
            }
        });

        Chip chipTous = view.findViewById(R.id.chipTous);
        Chip chipMois = view.findViewById(R.id.chipMois);
        Chip chipSemaine = view.findViewById(R.id.chipSemaine);
        Chip chipJour = view.findViewById(R.id.chipJour);

        chipTous.setOnClickListener(v -> afficherDepenses(toutesDepenses));
        chipMois.setOnClickListener(v -> filtrerParMois());
        chipSemaine.setOnClickListener(v -> filtrerParSemaine());
        chipJour.setOnClickListener(v -> filtrerParJour());

        fab.setOnClickListener(v -> startActivity(new Intent(getContext(), FormDepenseActivity.class)));
    }

    private void afficherDepenses(List<Depense> depenses) {
        if (depenses == null || depenses.isEmpty()) {
            recyclerDepenses.setVisibility(View.GONE);
            tvAucuneDepense.setVisibility(View.VISIBLE);
        } else {
            recyclerDepenses.setVisibility(View.VISIBLE);
            tvAucuneDepense.setVisibility(View.GONE);
            adapter.setDepenses(depenses);
        }
    }

    private void filtrerParMois() {
        String mois = DateUtils.getMoisActuel();
        String annee = DateUtils.getAnneeActuelle();
        depenseViewModel.getDepensesByMois(mois, annee).observe(getViewLifecycleOwner(), this::afficherDepenses);
    }

    private void filtrerParSemaine() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        long debutSemaine = cal.getTimeInMillis();

        List<Depense> filtrees = new ArrayList<>();
        for (Depense d : toutesDepenses) {
            if (d.date >= debutSemaine) filtrees.add(d);
        }
        afficherDepenses(filtrees);
    }

    private void filtrerParJour() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        long debutJour = cal.getTimeInMillis();

        List<Depense> filtrees = new ArrayList<>();
        for (Depense d : toutesDepenses) {
            if (d.date >= debutJour) filtrees.add(d);
        }
        afficherDepenses(filtrees);
    }
}