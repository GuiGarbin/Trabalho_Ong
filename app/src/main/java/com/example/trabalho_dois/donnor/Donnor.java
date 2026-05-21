package com.example.trabalho_dois.donnor;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "donnor_table")
public class Donnor implements Serializable {
    @PrimaryKey(autoGenerate = true)
    int id;
    private String name;

    public Donnor(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
