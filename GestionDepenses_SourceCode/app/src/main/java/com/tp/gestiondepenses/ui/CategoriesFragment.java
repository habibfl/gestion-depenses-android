package com.tp.gestiondepenses.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.adapter.CategorieAdapter;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.viewmodel.CategorieViewModel;

public class CategoriesFragment extends Fragment {

    private RecyclerView recyclerCategories;
    private CategorieAdapter adapter;
    private CategorieViewModel categorieViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_categories, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerCategories = view.findViewById(R.id.recyclerCategories);
        FloatingActionButton fab = view.findViewById(R.id.fabAjouterCategorie);

        adapter = new CategorieAdapter();
        recyclerCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerCategories.setAdapter(adapter);

        categorieViewModel = new ViewModelProvider(this).get(CategorieViewModel.class);

        categorieViewModel.getAllCategories().observe(getViewLifecycleOwner(), categories -> {
            if (categories != null) {
                adapter.setCategories(categories);
            }
        });

        adapter.setListener(new CategorieAdapter.OnCategorieClickListener() {
            @Override
            public void onCategorieClick(Categorie categorie) {
                afficherDialogModifier(categorie);
            }

            @Override
            public void onCategorieDelete(Categorie categorie) {
                if (categorie.estDefaut) {
                    Toast.makeText(getContext(), "Impossible de supprimer une catégorie par défaut", Toast.LENGTH_SHORT).show();
                    return;
                }
                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer")
                        .setMessage(getString(R.string.confirmation_suppression))
                        .setPositiveButton(getString(R.string.confirmer), (dialog, which) -> {
                            categorieViewModel.deleteCategorie(categorie);
                            Snackbar.make(view, getString(R.string.element_supprime), Snackbar.LENGTH_SHORT).show();
                        })
                        .setNegativeButton(getString(R.string.annuler), null)
                        .show();
            }
        });

        fab.setOnClickListener(v -> afficherDialogAjouter());
    }

    private void afficherDialogAjouter() {
        EditText etNom = new EditText(getContext());
        etNom.setHint("Nom de la catégorie");
        etNom.setTextColor(getResources().getColor(android.R.color.white, null));
        etNom.setHintTextColor(getResources().getColor(android.R.color.darker_gray, null));

        LinearLayout layout = new LinearLayout(getContext());
        layout.setPadding(48, 24, 48, 0);
        layout.addView(etNom);

        new AlertDialog.Builder(getContext())
                .setTitle("Nouvelle catégorie")
                .setView(layout)
                .setPositiveButton("Ajouter", (dialog, which) -> {
                    String nom = etNom.getText().toString().trim();
                    if (!nom.isEmpty()) {
                        Categorie categorie = new Categorie();
                        categorie.nom = nom;
                        categorie.couleur = "#E94560";
                        categorie.estDefaut = false;
                        categorieViewModel.insertCategorie(categorie);
                    }
                })
                .setNegativeButton(getString(R.string.annuler), null)
                .show();
    }

    private void afficherDialogModifier(Categorie categorie) {
        if (categorie.estDefaut) {
            Toast.makeText(getContext(), "Impossible de modifier une catégorie par défaut", Toast.LENGTH_SHORT).show();
            return;
        }

        EditText etNom = new EditText(getContext());
        etNom.setText(categorie.nom);
        etNom.setTextColor(getResources().getColor(android.R.color.white, null));

        LinearLayout layout = new LinearLayout(getContext());
        layout.setPadding(48, 24, 48, 0);
        layout.addView(etNom);

        new AlertDialog.Builder(getContext())
                .setTitle("Modifier la catégorie")
                .setView(layout)
                .setPositiveButton("Modifier", (dialog, which) -> {
                    String nom = etNom.getText().toString().trim();
                    if (!nom.isEmpty()) {
                        categorie.nom = nom;
                        categorieViewModel.updateCategorie(categorie);
                    }
                })
                .setNegativeButton(getString(R.string.annuler), null)
                .show();
    }
}