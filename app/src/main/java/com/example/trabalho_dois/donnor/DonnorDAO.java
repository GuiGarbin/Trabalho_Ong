package com.example.trabalho_dois.donnor;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DonnorDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Donnor donnor);

    @Delete
    void delete(Donnor donnor);

    @Query("SELECT * FROM donnor_table")
    LiveData<List<Donnor>> getDonnors();

    @Query("SELECT * FROM donnor_table WHERE id = :id")
    LiveData<Donnor> getDonnorById(int id);
}
