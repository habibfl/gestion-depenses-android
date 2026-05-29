package com.tp.gestiondepenses.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.model.Depense;
import com.tp.gestiondepenses.repository.DepenseRepository;

import java.util.List;

public class DepenseViewModel extends AndroidViewModel {

    private DepenseRepository repository;

    public DepenseViewModel(@NonNull Application application) {
        super(application);
        repository = new DepenseRepository(application);
    }

    public LiveData<List<Depense>> getAllDepenses() {
        return repository.getAllDepenses();
    }

    public LiveData<List<Depense>> getDepensesByMois(String mois, String annee) {
        return repository.getDepensesByMois(mois, annee);
    }

    public LiveData<List<Depense>> getDepensesByCategorie(int categorieId) {
        return repository.getDepensesByCategorie(categorieId);
    }

    public LiveData<Double> getTotalDepensesParMois(String mois, String annee) {
        return repository.getTotalDepensesParMois(mois, annee);
    }

    public LiveData<Double> getTotalParCategorie(int categorieId, String mois, String annee) {
        return repository.getTotalParCategorie(categorieId, mois, annee);
    }

    public void insertDepense(Depense depense) {
        repository.insertDepense(depense);
    }

    public void updateDepense(Depense depense) {
        repository.updateDepense(depense);
    }

    public void deleteDepense(Depense depense) {
        repository.deleteDepense(depense);
    }
}