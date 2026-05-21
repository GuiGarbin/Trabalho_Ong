package com.example.trabalho_dois.donnor;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DonnorDAO {
    @Insert
    long insert(Donnor donnor);

    @Delete
    void delete(Donnor donnor);

    @Query("SELECT * FROM donnor_table")
    public List<Donnor> getDonnors();
}
