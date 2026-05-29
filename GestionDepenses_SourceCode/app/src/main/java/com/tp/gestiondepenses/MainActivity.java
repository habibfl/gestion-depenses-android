package com.tp.gestiondepenses;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tp.gestiondepenses.ui.BudgetsFragment;
import com.tp.gestiondepenses.ui.CategoriesFragment;
import com.tp.gestiondepenses.ui.DashboardFragment;
import com.tp.gestiondepenses.ui.DepensesFragment;
import com.tp.gestiondepenses.ui.RevenusFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        bottomNavigationView = findViewById(R.id.bottomNavigation);

        chargerFragment(new DashboardFragment());

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment fragment;
            int id = item.getItemId();

            if (id == R.id.nav_accueil) {
                fragment = new DashboardFragment();
            } else if (id == R.id.nav_depenses) {
                fragment = new DepensesFragment();
            } else if (id == R.id.nav_revenus) {
                fragment = new RevenusFragment();
            } else if (id == R.id.nav_budgets) {
                fragment = new BudgetsFragment();
            } else if (id == R.id.nav_categories) {
                fragment = new CategoriesFragment();
            } else {
                fragment = new DashboardFragment();
            }

            chargerFragment(fragment);
            return true;
        });
    }

    private void chargerFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragmentContainer, fragment);
        transaction.commit();
    }
}