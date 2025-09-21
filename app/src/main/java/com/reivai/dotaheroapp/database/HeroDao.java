package com.reivai.dotaheroapp.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.reivai.dotaheroapp.model.HeroDota;

import java.util.List;

@Dao
public interface HeroDao {
    @Query("SELECT * FROM HeroDota")
    List<HeroDota> getAll();

    @Query("SELECT * FROM HeroDota WHERE id = :id LIMIT 1")
    HeroDota getById(int id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<HeroDota> heroes);

    @Update
    void update(HeroDota hero);

    @Query("UPDATE HeroDota set isFavorite = :fav WHERE id = :id")
    void setFavorite(int id, boolean fav);

    @Query("SELECT * FROM HeroDota WHERE isFavorite = 1")
    List<HeroDota> getFavorites();
}
