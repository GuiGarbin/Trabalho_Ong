package com.example.trabalho_dois.familiesList;

import com.example.trabalho_dois.necessityList.Necessity;

import java.io.Serializable;
import java.util.List;

public class Families implements Serializable {
    private int id;
    private List<String> membersNames;
    private List<Necessity> necessityList;

    public Families(int id, List<String> membersNames) {
        this.id = id;
        this.membersNames = membersNames;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getMembersNames() {
        return membersNames;
    }

    public void setMembersNames(List<String> membersNames) {
        this.membersNames = membersNames;
    }

    public List<Necessity> getNecessityList() {
        return necessityList;
    }

    public void setNecessityList(List<Necessity> necessityList) {
        this.necessityList = necessityList;
    }
}
