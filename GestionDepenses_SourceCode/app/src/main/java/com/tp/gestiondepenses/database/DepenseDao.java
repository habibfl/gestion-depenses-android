package com.tp.gestiondepenses.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.tp.gestiondepenses.model.Depense;

import java.util.List;

@Dao
public interface DepenseDao {

    @Insert
    void insertDepense(Depense depense);

    @Update
    void updateDepense(Depense depense);

    @Delete
    void deleteDepense(Depense depense);

    @Query("SELECT * FROM depenses ORDER BY date DESC")
    LiveData<List<Depense>> getAllDepenses();

    @Query("SELECT * FROM depenses WHERE strftime('%m', date/1000, 'unixepoch') = :mois AND strftime('%Y', date/1000, 'unixepoch') = :annee ORDER BY date DESC")
    LiveData<List<Depense>> getDepensesByMois(String mois, String annee);

    @Query("SELECT * FROM depenses WHERE categorieId = :categorieId ORDER BY date DESC")
    LiveData<List<Depense>> getDepensesByCategorie(int categorieId);

    @Query("SELECT SUM(montant) FROM depenses WHERE strftime('%m', date/1000, 'unixepoch') = :mois AND strftime('%Y', date/1000, 'unixepoch') = :annee")
    LiveData<Double> getTotalDepensesParMois(String mois, String annee);

    @Query("SELECT SUM(montant) FROM depenses WHERE categorieId = :categorieId AND strftime('%m', date/1000, 'unixepoch') = :mois AND strftime('%Y', date/1000, 'unixepoch') = :annee")
    LiveData<Double> getTotalParCategorie(int categorieId, String mois, String annee);
}