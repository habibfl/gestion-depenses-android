package com.tp.gestiondepenses.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.utils.CurrencyUtils;
import com.tp.gestiondepenses.utils.DateUtils;
import com.tp.gestiondepenses.viewmodel.DepenseViewModel;
import com.tp.gestiondepenses.viewmodel.RevenuViewModel;

import java.util.List;

public class DashboardFragment extends Fragment {

    private TextView tvSolde, tvTotalRevenus, tvTotalDepenses, tvAucuneTransaction;
    private LinearLayout layoutTransactions, layoutBudgetsCritiques;
    private DepenseViewModel depenseViewModel;
    private RevenuViewModel revenuViewModel;

    private double totalRevenus = 0;
    private double totalDepenses = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvSolde = view.findViewById(R.id.tvSolde);
        tvTotalRevenus = view.findViewById(R.id.tvTotalRevenus);
        tvTotalDepenses = view.findViewById(R.id.tvTotalDepenses);
        tvAucuneTransaction = view.findViewById(R.id.tvAucuneTransaction);
        layoutTransactions = view.findViewById(R.id.layoutTransactions);
        layoutBudgetsCritiques = view.findViewById(R.id.layoutBudgetsCritiques);

        depenseViewModel = new ViewModelProvider(this).get(DepenseViewModel.class);
        revenuViewModel = new ViewModelProvider(this).get(RevenuViewModel.class);

        String mois = DateUtils.getMoisActuel();
        String annee = DateUtils.getAnneeActuelle();

        depenseViewModel.getTotalDepensesParMois(mois, annee).observe(getViewLifecycleOwner(), total -> {
            totalDepenses = total != null ? total : 0;
            tvTotalDepenses.setText(CurrencyUtils.format(totalDepenses));
            updateSolde();
        });

        revenuViewModel.getTotalRevenusParMois(mois, annee).observe(getViewLifecycleOwner(), total -> {
            totalRevenus = total != null ? total : 0;
            tvTotalRevenus.setText(CurrencyUtils.format(totalRevenus));
            updateSolde();
        });

        depenseViewModel.getDepensesByMois(mois, annee).observe(getViewLifecycleOwner(), depenses -> {
            afficherDernieresTransactions(depenses);
        });
    }

    private void updateSolde() {
        double solde = totalRevenus - totalDepenses;
        tvSolde.setText(CurrencyUtils.format(Math.abs(solde)));
        if (solde >= 0) {
            tvSolde.setTextColor(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.solde_positif));
        } else {
            tvSolde.setTextColor(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.solde_negatif));
        }
    }

    private void afficherDernieresTransactions(List<Depense> depenses) {
        layoutTransactions.removeAllViews();

        if (depenses == null || depenses.isEmpty()) {
            tvAucuneTransaction.setVisibility(View.VISIBLE);
            return;
        }

        tvAucuneTransaction.setVisibility(View.GONE);
        int count = Math.min(depenses.size(), 5);

        for (int i = 0; i < count; i++) {
            Depense d = depenses.get(i);
            View itemView = LayoutInflater.from(getContext()).inflate(R.layout.item_depense, layoutTransactions, false);

            TextView tvCategorie = itemView.findViewById(R.id.tvCategorie);
            TextView tvDescription = itemView.findViewById(R.id.tvDescription);
            TextView tvDate = itemView.findViewById(R.id.tvDate);
            TextView tvMontant = itemView.findViewById(R.id.tvMontant);

            tvCategorie.setText("Dépense");
            tvDate.setText(DateUtils.formatDate(d.date));
            tvMontant.setText("- " + CurrencyUtils.format(d.montant));

            if (d.description != null && !d.description.isEmpty()) {
                tvDescription.setText(d.description);
                tvDescription.setVisibility(View.VISIBLE);
            } else {
                tvDescription.setVisibility(View.GONE);
            }

            layoutTransactions.addView(itemView);
        }
    }
}