package com.tp.gestiondepenses.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.tp.gestiondepenses.database.AppDatabase;
import com.tp.gestiondepenses.database.BudgetDao;
import com.tp.gestiondepenses.model.Budget;

import java.util.List;

public class BudgetRepository {

    private BudgetDao budgetDao;

    public BudgetRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        budgetDao = db.budgetDao();
    }

    public LiveData<List<Budget>> getAllBudgets() {
        return budgetDao.getAllBudgets();
    }

    public LiveData<Budget> getBudgetByCategorie(int categorieId, int mois, int annee) {
        return budgetDao.getBudgetByCategorie(categorieId, mois, annee);
    }

    public LiveData<Budget> getBudgetGlobal(int mois, int annee) {
        return budgetDao.getBudgetGlobal(mois, annee);
    }

    public void insertBudget(Budget budget) {
        AppDatabase.databaseWriteExecutor.execute(() -> budgetDao.insertBudget(budget));
    }

    public void updateBudget(Budget budget) {
        AppDatabase.databaseWriteExecutor.execute(() -> budgetDao.updateBudget(budget));
    }

    public void deleteBudget(Budget budget) {
        AppDatabase.databaseWriteExecutor.execute(() -> budgetDao.deleteBudget(budget));
    }
}