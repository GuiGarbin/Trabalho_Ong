package com.example.trabalho_dois.necessityList;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface NecessityDAO {
    @Insert
    void insert(Necessity necessity);

    @Update
    void update(Necessity necessity);

    @Delete
    void delete(Necessity necessity);

    @Query("SELECT * FROM necessity_table WHERE idFamily = :idFamily")
    List<Necessity> getSolicitation(int idFamily);

    @Query("SELECT * FROM necessity_table WHERE status=0 ORDER BY urgencyLevel DESC LIMIT 5")
    List<Necessity> getFiveAsked();

    @Query("SELECT * FROM necessity_table WHERE status=1 ORDER BY urgencyLevel DESC LIMIT 5")
    List<Necessity> getFiveNeeded();

    @Query("SELECT * FROM necessity_table WHERE status=2 ORDER BY urgencyLevel DESC LIMIT 5")
    List<Necessity> getFiveWaitingReceived();

    @Query("SELECT * FROM necessity_table WHERE status=3 ORDER BY date DESC LIMIT 5")
    List<Necessity> getFiveDone();


    @Query("SELECT * FROM necessity_table")
    List<Necessity> getAll();

    @Query("SELECT * FROM necessity_table WHERE status = 0 ORDER BY urgencyLevel DESC")
    List<Necessity> getAllNeeded();

    @Query("SELECT * FROM necessity_table WHERE status = 1")
    List<Necessity> getAllDone();

    @Query("DELETE FROM necessity_table")
    void deleteAll();

    @Query("SELECT * FROM necessity_table WHERE id = :id")
    Necessity getNecessityById(int id);
}
