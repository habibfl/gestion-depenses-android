package com.tp.gestiondepenses.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.database.AppDatabase;
import com.tp.gestiondepenses.database.RevenuDao;
import com.tp.gestiondepenses.model.Revenu;

import java.util.List;

public class RevenuRepository {

    private RevenuDao revenuDao;

    public RevenuRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        revenuDao = db.revenuDao();
    }

    public LiveData<List<Revenu>> getAllRevenus() {
        return revenuDao.getAllRevenus();
    }

    public LiveData<List<Revenu>> getRevenusByMois(String mois, String annee) {
        return revenuDao.getRevenusByMois(mois, annee);
    }

    public LiveData<Double> getTotalRevenusParMois(String mois, String annee) {
        return revenuDao.getTotalRevenusParMois(mois, annee);
    }

    public void insertRevenu(Revenu revenu) {
        AppDatabase.databaseWriteExecutor.execute(() -> revenuDao.insertRevenu(revenu));
    }

    public void updateRevenu(Revenu revenu) {
        AppDatabase.databaseWriteExecutor.execute(() -> revenuDao.updateRevenu(revenu));
    }

    public void deleteRevenu(Revenu revenu) {
        AppDatabase.databaseWriteExecutor.execute(() -> revenuDao.deleteRevenu(revenu));
    }
}