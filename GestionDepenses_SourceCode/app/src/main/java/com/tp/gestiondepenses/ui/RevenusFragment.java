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

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.tp.gestiondepenses.R;
import com.tp.gestiondepenses.adapter.RevenuAdapter;
import com.tp.gestiondepenses.model.Revenu;
import com.tp.gestiondepenses.viewmodel.RevenuViewModel;

public class RevenusFragment extends Fragment {

    private RecyclerView recyclerRevenus;
    private TextView tvAucunRevenu;
    private RevenuAdapter adapter;
    private RevenuViewModel revenuViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_revenus, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerRevenus = view.findViewById(R.id.recyclerRevenus);
        tvAucunRevenu = view.findViewById(R.id.tvAucunRevenu);
        FloatingActionButton fab = view.findViewById(R.id.fabAjouterRevenu);

        adapter = new RevenuAdapter();
        recyclerRevenus.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerRevenus.setAdapter(adapter);

        revenuViewModel = new ViewModelProvider(this).get(RevenuViewModel.class);

        revenuViewModel.getAllRevenus().observe(getViewLifecycleOwner(), revenus -> {
            if (revenus == null || revenus.isEmpty()) {
                recyclerRevenus.setVisibility(View.GONE);
                tvAucunRevenu.setVisibility(View.VISIBLE);
            } else {
                recyclerRevenus.setVisibility(View.VISIBLE);
                tvAucunRevenu.setVisibility(View.GONE);
                adapter.setRevenus(revenus);
            }
        });

        adapter.setListener(new RevenuAdapter.OnRevenuClickListener() {
            @Override
            public void onRevenuClick(Revenu revenu) {
                Intent intent = new Intent(getContext(), FormRevenuActivity.class);
                intent.putExtra("revenu_id", revenu.id);
                intent.putExtra("montant", revenu.montant);
                intent.putExtra("source", revenu.source);
                intent.putExtra("description", revenu.description);
                intent.putExtra("date", revenu.date);
                startActivity(intent);
            }

            @Override
            public void onRevenuLongClick(Revenu revenu) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Supprimer")
                        .setMessage(getString(R.string.confirmation_suppression))
                        .setPositiveButton(getString(R.string.confirmer), (dialog, which) -> {
                            revenuViewModel.deleteRevenu(revenu);
                            Snackbar.make(view, getString(R.string.element_supprime), Snackbar.LENGTH_SHORT).show();
                        })
                        .setNegativeButton(getString(R.string.annuler), null)
                        .show();
            }
        });

        fab.setOnClickListener(v -> startActivity(new Intent(getContext(), FormRevenuActivity.class)));
    }
}