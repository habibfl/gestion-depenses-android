package com.tp.gestiondepenses.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Revenu;
import com.tp.gestiondepenses.utils.CurrencyUtils;
import com.tp.gestiondepenses.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class RevenuAdapter extends RecyclerView.Adapter<RevenuAdapter.RevenuViewHolder> {

    private List<Revenu> revenus = new ArrayList<>();
    private OnRevenuClickListener listener;

    public interface OnRevenuClickListener {
        void onRevenuClick(Revenu revenu);
        void onRevenuLongClick(Revenu revenu);
    }

    public void setListener(OnRevenuClickListener listener) {
        this.listener = listener;
    }

    public void setRevenus(List<Revenu> revenus) {
        this.revenus = revenus;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RevenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_revenu, parent, false);
        return new RevenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RevenuViewHolder holder, int position) {
        Revenu revenu = revenus.get(position);

        holder.tvSource.setText(revenu.source);

        if (revenu.description != null && !revenu.description.isEmpty()) {
            holder.tvDescription.setText(revenu.description);
            holder.tvDescription.setVisibility(View.VISIBLE);
        } else {
            holder.tvDescription.setVisibility(View.GONE);
        }

        holder.tvDate.setText(DateUtils.formatDate(revenu.date));
        holder.tvMontant.setText("+ " + CurrencyUtils.format(revenu.montant));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onRevenuClick(revenu);
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onRevenuLongClick(revenu);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return revenus.size();
    }

    static class RevenuViewHolder extends RecyclerView.ViewHolder {
        TextView tvSource, tvDescription, tvDate, tvMontant;

        RevenuViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSource = itemView.findViewById(R.id.tvSource);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvMontant = itemView.findViewById(R.id.tvMontant);
        }
    }
}