package com.tp.gestiondepenses.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.utils.CurrencyUtils;
import com.tp.gestiondepenses.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class DepenseAdapter extends RecyclerView.Adapter<DepenseAdapter.DepenseViewHolder> {

    private List<Depense> depenses = new ArrayList<>();
    private List<String> nomsCategories = new ArrayList<>();
    private OnDepenseClickListener listener;

    public interface OnDepenseClickListener {
        void onDepenseClick(Depense depense);
        void onDepenseLongClick(Depense depense);
    }

    public void setListener(OnDepenseClickListener listener) {
        this.listener = listener;
    }

    public void setDepenses(List<Depense> depenses) {
        this.depenses = depenses;
        notifyDataSetChanged();
    }

    public void setNomsCategories(List<String> noms) {
        this.nomsCategories = noms;
    }

    @NonNull
    @Override
    public DepenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_depense, parent, false);
        return new DepenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DepenseViewHolder holder, int position) {
        Depense depense = depenses.get(position);

        if (position < nomsCategories.size()) {
            holder.tvCategorie.setText(nomsCategories.get(position));
        } else {
            holder.tvCategorie.setText("Catégorie");
        }

        if (depense.description != null && !depense.description.isEmpty()) {
            holder.tvDescription.setText(depense.description);
            holder.tvDescription.setVisibility(View.VISIBLE);
        } else {
            holder.tvDescription.setVisibility(View.GONE);
        }

        holder.tvDate.setText(DateUtils.formatDate(depense.date));
        holder.tvMontant.setText("- " + CurrencyUtils.format(depense.montant));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onDepenseClick(depense);
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onDepenseLongClick(depense);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return depenses.size();
    }

    static class DepenseViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategorie, tvDescription, tvDate, tvMontant;

        DepenseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategorie = itemView.findViewById(R.id.tvCategorie);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvMontant = itemView.findViewById(R.id.tvMontant);
        }
    }
}