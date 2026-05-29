package com.tp.gestiondepenses.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.model.Revenu;
import com.tp.gestiondepenses.repository.RevenuRepository;

import java.util.List;

public class RevenuViewModel extends AndroidViewModel {

    private RevenuRepository repository;

    public RevenuViewModel(@NonNull Application application) {
        super(application);
        repository = new RevenuRepository(application);
    }

    public LiveData<List<Revenu>> getAllRevenus() {
        return repository.getAllRevenus();
    }

    public LiveData<List<Revenu>> getRevenusByMois(String mois, String annee) {
        return repository.getRevenusByMois(mois, annee);
    }

    public LiveData<Double> getTotalRevenusParMois(String mois, String annee) {
        return repository.getTotalRevenusParMois(mois, annee);
    }

    public void insertRevenu(Revenu revenu) {
        repository.insertRevenu(revenu);
    }

    public void updateRevenu(Revenu revenu) {
        repository.updateRevenu(revenu);
    }

    public void deleteRevenu(Revenu revenu) {
        repository.deleteRevenu(revenu);
    }
}