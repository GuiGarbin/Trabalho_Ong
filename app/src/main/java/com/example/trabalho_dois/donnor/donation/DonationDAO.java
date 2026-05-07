package com.example.trabalho_dois.donnor.donation;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.trabalho_dois.necessityList.Necessity;

import java.util.List;

@Dao
public interface DonationDAO {
    @Insert
    void insert(Donation donation);

    @Update
    void update(Donation donation);

    @Delete
    void delete(Donation donation);

    @Query("SELECT * FROM donation_table")
    List<Donation> getAll();
}
