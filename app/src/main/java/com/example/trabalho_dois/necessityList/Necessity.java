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
    private Date deadline;
    private int urgencyLevel;
    private int quantity;
    public static final int STATUS_ASKED = 0;
    public static final int STATUS_NEEDED = 1;
    public static final int STATUS_SENT = 2;
    public static final int STATUS_DONE = 3;
    private int status;
    private int idFamily;

    //Metodo usado pelo admin, status sempre comeca como needed
    public Necessity(String name, Date date, int urgencyLevel){
        this.name = name;
        this.date = date;
        this.urgencyLevel = urgencyLevel;
        this.status = STATUS_NEEDED;
        this.idFamily = -1;
    }

    @Ignore
    public Necessity(){}

    //metodo usado pela familie, precisa passar pelo admin para mudar status
    @Ignore
    public Necessity(String name, int quantity, int idFamily) {
        this.name = name;
        this.quantity = quantity;
        this.status = STATUS_ASKED;
        this.idFamily = idFamily;
        this.date = new Date();
    }

    @Ignore
    public Necessity(String name, int quantity, int urgency, Date date){
        this.name = name;
        this.quantity = quantity;
        this.urgencyLevel = urgency;
        this.date = date;
        this.status = STATUS_NEEDED;
        this.idFamily = -1;
    }

    @Ignore
    public Necessity(String name, int quantity, int idFamily,Date date, Date deadline) {
        this.name = name;
        this.quantity = quantity;
        this.status = STATUS_ASKED;
        this.idFamily = idFamily;
        this.date = date;
        this.deadline = deadline;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}
