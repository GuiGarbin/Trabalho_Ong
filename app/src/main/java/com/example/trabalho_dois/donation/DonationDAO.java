package com.example.trabalho_dois.donation;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface DonationDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Donation donation);

    @Update
    void update(Donation donation);

    @Delete
    void delete(Donation donation);

    @Query("SELECT * FROM donation_table WHERE status = 0 LIMIT 5 ")
    LiveData<List<Donation>> getFive();

    @Query("SELECT * FROM donation_table WHERE status = 0")
    LiveData<List<Donation>> getDonationAvailable();

    @Query("SELECT * FROM donation_table WHERE status = 1")
    LiveData<List<Donation>> getDonationDone();

    @Query("SELECT * FROM donation_table")
    LiveData<List<Donation>> getAll();

    @Query("SELECT * FROM donation_table")
    List<Donation> getAllList();
}
