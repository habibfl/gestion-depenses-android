package com.tp.gestiondepenses.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.model.Categorie;

import java.util.ArrayList;
import java.util.List;

public class CategorieAdapter extends RecyclerView.Adapter<CategorieAdapter.CategorieViewHolder> {

    private List<Categorie> categories = new ArrayList<>();
    private OnCategorieClickListener listener;

    public interface OnCategorieClickListener {
        void onCategorieClick(Categorie categorie);
        void onCategorieDelete(Categorie categorie);
    }

    public void setListener(OnCategorieClickListener listener) {
        this.listener = listener;
    }

    public void setCategories(List<Categorie> categories) {
        this.categories = categories;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategorieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_categorie, parent, false);
        return new CategorieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategorieViewHolder holder, int position) {
        Categorie categorie = categories.get(position);
        holder.tvNom.setText(categorie.nom);

        try {
            holder.viewCouleur.setBackgroundColor(Color.parseColor(categorie.couleur));
        } catch (Exception e) {
            holder.viewCouleur.setBackgroundColor(Color.parseColor("#E94560"));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onCategorieClick(categorie);
        });

        holder.btnSupprimer.setOnClickListener(v -> {
            if (listener != null) listener.onCategorieDelete(categorie);
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class CategorieViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom;
        View viewCouleur;
        ImageView btnSupprimer;

        CategorieViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tvNom);
            viewCouleur = itemView.findViewById(R.id.viewCouleur);
            btnSupprimer = itemView.findViewById(R.id.btnSupprimer);
        }
    }
}