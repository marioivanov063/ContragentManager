package org.bklvsc.myapplication.update_contragent;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import org.bklvsc.myapplication.ContragentInfo;

import java.util.List;

@Dao
public interface ContragentDao {
    @Query("SELECT * FROM contragent_info WHERE id = :id")
    ContragentInfo getContragentById(int id);

    @Query("SELECT * FROM contragent_info")
    List<ContragentInfo> getFavoriteContragents();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insertContragentInFavorites(ContragentInfo contragent);

    @Update
    int updateContragentInFavorites(ContragentInfo contragent);

    @Delete
    int removeContragentFromFavorites(ContragentInfo contragent);
}
