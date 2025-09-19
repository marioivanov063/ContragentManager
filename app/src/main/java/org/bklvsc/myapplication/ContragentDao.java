package org.bklvsc.myapplication;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ContragentDao {
    @Query("SELECT * FROM contragentinfo WHERE isFavourite = 1")
    LiveData<List<ContragentInfo>> getFavoriteContragents();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertContragents(List<ContragentInfo> contragents);

    @Query("SELECT * FROM contragentinfo")
    LiveData<List<ContragentInfo>> getAllContragents();

    @Delete
    void removeContragentFromFavorites(ContragentInfo contragent);
}
