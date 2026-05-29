package com.tp.gestiondepenses.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.model.Budget;
import com.tp.gestiondepenses.repository.BudgetRepository;

import java.util.List;

public class BudgetViewModel extends AndroidViewModel {

    private BudgetRepository repository;

    public BudgetViewModel(@NonNull Application application) {
        super(application);
        repository = new BudgetRepository(application);
    }

    public LiveData<List<Budget>> getAllBudgets() {
        return repository.getAllBudgets();
    }

    public LiveData<Budget> getBudgetByCategorie(int categorieId, int mois, int annee) {
        return repository.getBudgetByCategorie(categorieId, mois, annee);
    }

    public LiveData<Budget> getBudgetGlobal(int mois, int annee) {
        return repository.getBudgetGlobal(mois, annee);
    }

    public void insertBudget(Budget budget) {
        repository.insertBudget(budget);
    }

    public void updateBudget(Budget budget) {
        repository.updateBudget(budget);
    }

    public void deleteBudget(Budget budget) {
        repository.deleteBudget(budget);
    }
}