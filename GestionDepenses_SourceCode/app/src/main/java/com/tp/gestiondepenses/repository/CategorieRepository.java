package com.tp.gestiondepenses.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.database.AppDatabase;
import com.tp.gestiondepenses.database.CategorieDao;
import com.tp.gestiondepenses.database.RubriqueDao;
import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.model.Rubrique;

import java.util.List;

public class CategorieRepository {

    private CategorieDao categorieDao;
    private RubriqueDao rubriqueDao;

    public CategorieRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        categorieDao = db.categorieDao();
        rubriqueDao = db.rubriqueDao();
    }

    public LiveData<List<Categorie>> getAllCategories() {
        return categorieDao.getAllCategories();
    }

    public LiveData<List<Rubrique>> getRubriquesByCategorie(int categorieId) {
        return rubriqueDao.getRubriquesByCategorie(categorieId);
    }

    public LiveData<List<Rubrique>> getAllRubriques() {
        return rubriqueDao.getAllRubriques();
    }

    public void insertCategorie(Categorie categorie) {
        AppDatabase.databaseWriteExecutor.execute(() -> categorieDao.insertCategorie(categorie));
    }

    public void updateCategorie(Categorie categorie) {
        AppDatabase.databaseWriteExecutor.execute(() -> categorieDao.updateCategorie(categorie));
    }

    public void deleteCategorie(Categorie categorie) {
        AppDatabase.databaseWriteExecutor.execute(() -> categorieDao.deleteCategorie(categorie));
    }

    public void insertRubrique(Rubrique rubrique) {
        AppDatabase.databaseWriteExecutor.execute(() -> rubriqueDao.insertRubrique(rubrique));
    }

    public void deleteRubrique(Rubrique rubrique) {
        AppDatabase.databaseWriteExecutor.execute(() -> rubriqueDao.deleteRubrique(rubrique));
    }
}