package com.tp.gestiondepenses.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Budget;
import com.tp.gestiondepenses.utils.CurrencyUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BudgetAdapter extends RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder> {

    private List<Budget> budgets = new ArrayList<>();
    private Map<Integer, String> nomsCategories = new HashMap<>();
    private Map<Integer, Double> depensesParCategorie = new HashMap<>();
    private OnBudgetClickListener listener;

    public interface OnBudgetClickListener {
        void onBudgetClick(Budget budget);
    }

    public void setListener(OnBudgetClickListener listener) {
        this.listener = listener;
    }

    public void setBudgets(List<Budget> budgets) {
        this.budgets = budgets;
        notifyDataSetChanged();
    }

    public void setNomsCategories(Map<Integer, String> noms) {
        this.nomsCategories = noms;
        notifyDataSetChanged();
    }

    public void setDepensesParCategorie(Map<Integer, Double> depenses) {
        this.depensesParCategorie = depenses;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BudgetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_budget, parent, false);
        return new BudgetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BudgetViewHolder holder, int position) {
        Budget budget = budgets.get(position);

        String nomCategorie = nomsCategories.getOrDefault(budget.categorieId, "Catégorie");
        holder.tvNomCategorie.setText(nomCategorie);

        double depense = depensesParCategorie.getOrDefault(budget.categorieId, 0.0);
        double pourcentage = budget.montantPlafond > 0 ? (depense / budget.montantPlafond) * 100 : 0;
        int pct = (int) Math.min(pourcentage, 100);

        holder.progressBudget.setProgress(pct);
        holder.tvPourcentage.setText(pct + "%");
        holder.tvConsomme.setText("Consommé : " + CurrencyUtils.format(depense));
        holder.tvRestant.setText("Restant : " + CurrencyUtils.format(Math.max(0, budget.montantPlafond - depense)));

        if (pourcentage < 70) {
            holder.tvPourcentage.setTextColor(Color.parseColor("#2ECC71"));
        } else if (pourcentage < 90) {
            holder.tvPourcentage.setTextColor(Color.parseColor("#F39C12"));
        } else {
            holder.tvPourcentage.setTextColor(Color.parseColor("#E74C3C"));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onBudgetClick(budget);
        });
    }

    @Override
    public int getItemCount() {
        return budgets.size();
    }

    static class BudgetViewHolder extends RecyclerView.ViewHolder {
        TextView tvNomCategorie, tvPourcentage, tvConsomme, tvRestant;
        ProgressBar progressBudget;

        BudgetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNomCategorie = itemView.findViewById(R.id.tvNomCategorie);
            tvPourcentage = itemView.findViewById(R.id.tvPourcentage);
            tvConsomme = itemView.findViewById(R.id.tvConsomme);
            tvRestant = itemView.findViewById(R.id.tvRestant);
            progressBudget = itemView.findViewById(R.id.progressBudget);
        }
    }
}