package com.example.trabalho_dois.families;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FamiliesDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Families families);

    @Update
    void update(Families families);

    @Delete
    void delete(Families families);

    @Query("SELECT * FROM families_table")
    LiveData<List<Families>> getFamilies();

    @Transaction
    @Query("SELECT * FROM families_table")
    LiveData<List<FamilyWithNecessities>> getFamiliesWithNecessities();

    @Query("SELECT * FROM families_table WHERE id = :id")
    LiveData<Families> getFamilyById(int id);

    @Query("DELETE FROM families_table")
    void deleteAll();

    @Query("SELECT * FROM families_table")
    List<Families> getAllList();
}
