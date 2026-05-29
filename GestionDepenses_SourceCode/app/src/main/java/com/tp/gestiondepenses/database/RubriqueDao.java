package com.tp.gestiondepenses.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.tp.gestiondepenses.model.Rubrique;

import java.util.List;

@Dao
public interface RubriqueDao {

    @Insert
    void insertRubrique(Rubrique rubrique);

    @Update
    void updateRubrique(Rubrique rubrique);

    @Delete
    void deleteRubrique(Rubrique rubrique);

    @Query("SELECT * FROM rubriques WHERE categorieId = :categorieId")
    LiveData<List<Rubrique>> getRubriquesByCategorie(int categorieId);

    @Query("SELECT * FROM rubriques")
    LiveData<List<Rubrique>> getAllRubriques();
}