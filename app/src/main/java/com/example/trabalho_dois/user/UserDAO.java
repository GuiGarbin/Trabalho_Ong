package com.example.trabalho_dois.user;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(User user);

    @Delete
    void delete(User user);

    @Query("DELETE FROM user_table")
    void deleteAll();

    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    User login(String email, String password);

    @Query("SELECT * FROM user_table")
    LiveData<List<User>> getAll();

    @Query("SELECT * FROM user_table")
    List<User> getAllList();

    @Query("SELECT * FROM user_table WHERE ownerId = :id")
    LiveData<List<User>> getWithId(int id);

    @Query("SELECT * FROM user_table WHERE role = :typeUser")
    LiveData<List<User>> getPerType(int typeUser);
}
