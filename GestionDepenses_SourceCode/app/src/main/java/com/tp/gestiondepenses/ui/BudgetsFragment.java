package com.tp.gestiondepenses.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.adapter.BudgetAdapter;
import com.tp.gestiondepenses.model.Budget;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.utils.CurrencyUtils;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.BudgetViewModel;
import com.tp.gestiondepenses.viewmodel.CategorieViewModel;
import com.tp.gestiondepenses.viewmodel.DepenseViewModel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BudgetsFragment extends Fragment {

    private RecyclerView recyclerBudgets;
    private TextView tvAucunBudget, tvBudgetGlobalConsomme, tvBudgetGlobalPlafond;
    private ProgressBar progressGlobal;
    private BudgetAdapter adapter;
    private BudgetViewModel budgetViewModel;
    private CategorieViewModel categorieViewModel;
    private DepenseViewModel depenseViewModel;
    private Map<Integer, String> nomsCategories = new HashMap<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_budgets, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerBudgets = view.findViewById(R.id.recyclerBudgets);
        tvAucunBudget = view.findViewById(R.id.tvAucunBudget);
        tvBudgetGlobalConsomme = view.findViewById(R.id.tvBudgetGlobalConsomme);
        tvBudgetGlobalPlafond = view.findViewById(R.id.tvBudgetGlobalPlafond);
        progressGlobal = view.findViewById(R.id.progressGlobal);
        FloatingActionButton fab = view.findViewById(R.id.fabAjouterBudget);

        adapter = new BudgetAdapter();
        recyclerBudgets.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerBudgets.setAdapter(adapter);

        budgetViewModel = new ViewModelProvider(this).get(BudgetViewModel.class);
        categorieViewModel = new ViewModelProvider(this).get(CategorieViewModel.class);
        depenseViewModel = new ViewModelProvider(this).get(DepenseViewModel.class);

        int mois = DateUtils.getMoisInt();
        int annee = DateUtils.getAnneeInt();
        String moisStr = DateUtils.getMoisActuel();
        String anneeStr = DateUtils.getAnneeActuelle();

        categorieViewModel.getAllCategories().observe(getViewLifecycleOwner(), categories -> {
            if (categories != null) {
                for (Categorie c : categories) {
                    nomsCategories.put(c.id, c.nom);
                }
                adapter.setNomsCategories(nomsCategories);
            }
        });

        budgetViewModel.getAllBudgets().observe(getViewLifecycleOwner(), budgets -> {
            if (budgets == null || budgets.isEmpty()) {
                recyclerBudgets.setVisibility(View.GONE);
                tvAucunBudget.setVisibility(View.VISIBLE);
            } else {
                recyclerBudgets.setVisibility(View.VISIBLE);
                tvAucunBudget.setVisibility(View.GONE);
                adapter.setBudgets(budgets);
            }
        });

        budgetViewModel.getBudgetGlobal(mois, annee).observe(getViewLifecycleOwner(), budgetGlobal -> {
            if (budgetGlobal != null) {
                tvBudgetGlobalPlafond.setText("/ " + CurrencyUtils.format(budgetGlobal.montantPlafond));
                depenseViewModel.getTotalDepensesParMois(moisStr, anneeStr).observe(getViewLifecycleOwner(), total -> {
                    double depenses = total != null ? total : 0;
                    tvBudgetGlobalConsomme.setText(CurrencyUtils.format(depenses));
                    int pct = (int) Math.min((depenses / budgetGlobal.montantPlafond) * 100, 100);
                    progressGlobal.setProgress(pct);
                });
            }
        });

        depenseViewModel.getTotalDepensesParMois(moisStr, anneeStr).observe(getViewLifecycleOwner(), total -> {
            double depenses = total != null ? total : 0;
            tvBudgetGlobalConsomme.setText(CurrencyUtils.format(depenses));
        });

        adapter.setListener(budget -> {
            Intent intent = new Intent(getContext(), FormBudgetActivity.class);
            intent.putExtra("budget_id", budget.id);
            intent.putExtra("categorie_id", budget.categorieId != null ? budget.categorieId : -1);
            intent.putExtra("montant_plafond", budget.montantPlafond);
            startActivity(intent);
        });

        fab.setOnClickListener(v -> startActivity(new Intent(getContext(), FormBudgetActivity.class)));
    }
}