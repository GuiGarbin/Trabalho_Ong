package com.example.trabalho_dois.familiesList;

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
    public List<Families> getFamilies();

    @Transaction
    @Query("SELECT * FROM families_table")
    public List<FamilyWithNecessities> getFamiliesWithNecessities();

    @Query("DELETE FROM families_table")
    void deleteAll();
}
