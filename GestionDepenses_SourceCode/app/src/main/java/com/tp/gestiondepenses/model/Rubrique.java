package com.tp.gestiondepenses.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "rubriques",
        foreignKeys = @ForeignKey(
                entity = Categorie.class,
                parentColumns = "id",
                childColumns = "categorieId",
                onDelete = ForeignKey.CASCADE
        )
)
public class Rubrique {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public int categorieId;
    public String nom;
}