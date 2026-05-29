package com.tp.gestiondepenses.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "budgets")
public class Budget {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public Integer categorieId;
    public double montantPlafond;
    public String periode;
    public int mois;
    public int annee;
}