package com.example.trabalho_dois.familiesList;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.trabalho_dois.necessityList.Necessity;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "families_table")
public class Families implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String familyName;
    private List<String> membersNames;

    public Families(String familyName, List<String> membersNames) {
        this.familyName = familyName;
        this.membersNames = membersNames;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public List<String> getMembersNames() {
        return membersNames;
    }

    public void setMembersNames(List<String> membersNames) {
        this.membersNames = membersNames;
    }

}
