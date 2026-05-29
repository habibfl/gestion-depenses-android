package com.tp.gestiondepenses.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.database.AppDatabase;
import com.tp.gestiondepenses.database.DepenseDao;
import com.tp.gestiondepenses.model.Depense;

import java.util.List;

public class DepenseRepository {

    private DepenseDao depenseDao;

    public DepenseRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        depenseDao = db.depenseDao();
    }

    public LiveData<List<Depense>> getAllDepenses() {
        return depenseDao.getAllDepenses();
    }

    public LiveData<List<Depense>> getDepensesByMois(String mois, String annee) {
        return depenseDao.getDepensesByMois(mois, annee);
    }

    public LiveData<List<Depense>> getDepensesByCategorie(int categorieId) {
        return depenseDao.getDepensesByCategorie(categorieId);
    }

    public LiveData<Double> getTotalDepensesParMois(String mois, String annee) {
        return depenseDao.getTotalDepensesParMois(mois, annee);
    }

    public LiveData<Double> getTotalParCategorie(int categorieId, String mois, String annee) {
        return depenseDao.getTotalParCategorie(categorieId, mois, annee);
    }

    public void insertDepense(Depense depense) {
        AppDatabase.databaseWriteExecutor.execute(() -> depenseDao.insertDepense(depense));
    }

    public void updateDepense(Depense depense) {
        AppDatabase.databaseWriteExecutor.execute(() -> depenseDao.updateDepense(depense));
    }

    public void deleteDepense(Depense depense) {
        AppDatabase.databaseWriteExecutor.execute(() -> depenseDao.deleteDepense(depense));
    }
}