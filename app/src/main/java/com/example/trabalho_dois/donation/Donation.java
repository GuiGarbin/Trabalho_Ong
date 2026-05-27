package com.example.trabalho_dois.donation;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "donation_table")
public class Donation implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private Date date;
    private int quantity;
    private int status;
    public static  final int STATUS_AVAILABLE = 0;
    public static final int STATUS_DONE=1;
    private int idNecessity;

    public Donation(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
        this.id = STATUS_AVAILABLE;
    }

    @Ignore
    public Donation(){}

    public int getId() {
        return id;
    }

    public int getIdNecessity() {
        return idNecessity;
    }

    public void setIdNecessity(int idNecessity) {
        this.idNecessity = idNecessity;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
