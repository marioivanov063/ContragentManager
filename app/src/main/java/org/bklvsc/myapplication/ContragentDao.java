package org.bklvsc.myapplication;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import retrofit2.Call;

@Dao
public interface ContragentDao {
    @Query("SELECT * FROM contragent_info WHERE id = :id")
    ContragentInfo getContragentById(int id);

    @Query("SELECT * FROM contragent_info")
    List<ContragentInfo> getFavoriteContragents();

    @Insert
    long insertContragentInFavorites(ContragentInfo contragents);

    @Delete
    int removeContragentFromFavorites(ContragentInfo contragent);
}
