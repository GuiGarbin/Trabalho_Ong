package com.example.trabalho_dois.necessityList;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface NecessityDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Necessity necessity);

    @Update
    void update(Necessity necessity);

    @Delete
    void delete(Necessity necessity);

    @Query("SELECT * FROM necessity_table WHERE idFamily = :idFamily AND status = 0 OR status = 1")
    LiveData<List<Necessity>> getSolicitation(int idFamily);

    @Query("SELECT * FROM necessity_table WHERE idFamily = :idFamily AND status = 2")
    LiveData<List<Necessity>> getDelivered(int idFamily);

    @Query("SELECT * FROM necessity_table WHERE idFamily = :idFamily")
    LiveData<List<Necessity>> getAllFromFamily(int idFamily);

    @Query("SELECT * FROM necessity_table WHERE status=0 ORDER BY urgencyLevel DESC LIMIT 5")
    LiveData<List<Necessity>> getFiveAsked();

    @Query("SELECT * FROM necessity_table WHERE status=1 ORDER BY urgencyLevel DESC LIMIT 5")
    LiveData<List<Necessity>> getFiveNeeded();

    @Query("SELECT * FROM necessity_table WHERE status=2 ORDER BY urgencyLevel DESC LIMIT 5")
    LiveData<List<Necessity>> getFiveSent();

    @Query("SELECT * FROM necessity_table WHERE status=3 ORDER BY date DESC LIMIT 5")
    LiveData<List<Necessity>> getFiveDone();

    @Query("SELECT * FROM necessity_table WHERE status = 0 ORDER BY urgencyLevel DESC")
    LiveData<List<Necessity>> getAllAsked();

    @Query("SELECT * FROM necessity_table WHERE status = 1 ORDER BY urgencyLevel DESC")
    LiveData<List<Necessity>> getAllNeeded();

    @Query("SELECT * FROM necessity_table WHERE status = 2 ORDER BY urgencyLevel DESC")
    LiveData<List<Necessity>> getAllSent();

    @Query("SELECT * FROM necessity_table WHERE status = 3 ORDER BY date DESC")
    LiveData<List<Necessity>> getAllDone();

    @Query("SELECT * FROM necessity_table")
    LiveData<List<Necessity>> getAll();

    @Query("SELECT * FROM necessity_table")
    List<Necessity> getAllList();

    @Query("DELETE FROM necessity_table")
    void deleteAll();

    @Query("SELECT * FROM necessity_table WHERE id = :id")
    LiveData<Necessity> getNecessityById(int id);
}
