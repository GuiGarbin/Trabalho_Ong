package com.example.trabalho_dois.families;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.example.trabalho_dois.necessityList.Necessity;

import java.util.List;

public class FamilyWithNecessities {
    @Embedded
    public Families family;

    @Relation(
            parentColumn = "id",        // ID na classe Family
            entityColumn = "idFamily"   // Campo correspondente na classe Necessity
    )
    public List<Necessity> necessities;
}
