package com.tp.gestiondepenses.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.model.Categorie;
import com.tp.gestiondepenses.model.Rubrique;
import com.tp.gestiondepenses.repository.CategorieRepository;

import java.util.List;

public class CategorieViewModel extends AndroidViewModel {

    private CategorieRepository repository;

    public CategorieViewModel(@NonNull Application application) {
        super(application);
        repository = new CategorieRepository(application);
    }

    public LiveData<List<Categorie>> getAllCategories() {
        return repository.getAllCategories();
    }

    public LiveData<List<Rubrique>> getRubriquesByCategorie(int categorieId) {
        return repository.getRubriquesByCategorie(categorieId);
    }

    public LiveData<List<Rubrique>> getAllRubriques() {
        return repository.getAllRubriques();
    }

    public void insertCategorie(Categorie categorie) {
        repository.insertCategorie(categorie);
    }

    public void updateCategorie(Categorie categorie) {
        repository.updateCategorie(categorie);
    }

    public void deleteCategorie(Categorie categorie) {
        repository.deleteCategorie(categorie);
    }

    public void insertRubrique(Rubrique rubrique) {
        repository.insertRubrique(rubrique);
    }

    public void deleteRubrique(Rubrique rubrique) {
        repository.deleteRubrique(rubrique);
    }
}