package com.tp.gestiondepenses.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "depenses",
        foreignKeys = {
                @ForeignKey(
                        entity = Categorie.class,
                        parentColumns = "id",
                        childColumns = "categorieId",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class Depense {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public int categorieId;
    public Integer rubriqueId;
    public double montant;
    public long date;
    public String description;
    public String moyenPaiement;
    public long createdAt;
}