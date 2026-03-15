package com.example.lab10.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PersonDao {
    @Query("SELECT * FROM person ORDER BY uid DESC")
    List<Person> getAll();

    @Query("SELECT * FROM person WHERE uid = :personId LIMIT 1")
    Person findById(int personId);

    @Insert
    void insert(Person person);

    @Update
    void update(Person person);

    @Delete
    void delete(Person person);
}
