package com.example.trabalho_dois.families;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "families_table")
public class Families implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String familyName;
    private List<String> membersNames;

    @Ignore
    public Families(){

    }

    @Ignore
    public Families(String familyName) {
        this.familyName = familyName;
    }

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
