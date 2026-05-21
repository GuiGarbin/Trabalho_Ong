package com.example.trabalho_dois.necessityList;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "necessity_table")
public class Necessity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private Date date;
    private int urgencyLevel;
    //0=requerido, 1=aceito, 2=enviado, 3=finalizado
    private int status;
    private int idFamily;

    public Necessity(String name, Date date, int urgencyLevel){
        this.name = name;
        this.date = date;
        this.urgencyLevel = urgencyLevel;
        this.status = 1;
    }

    @Ignore
    public Necessity(String name, Date date, int urgencyLevel, int status, int idFamily) {
        this.name = name;
        this.date = date;
        this.urgencyLevel = urgencyLevel;
        this.status = status;
        this.idFamily = idFamily;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(int urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getIdFamily() {
        return idFamily;
    }

    public void setIdFamily(int idFamily) {
        this.idFamily = idFamily;
    }
}
