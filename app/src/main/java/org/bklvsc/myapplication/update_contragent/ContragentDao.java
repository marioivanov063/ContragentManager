package org.bklvsc.myapplication.update_contragent;

import androidx.lifecycle.LiveData;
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
    @Query("SELECT * FROM contragent_info")
    LiveData<List<ContragentInfo>> getContragents();

    @Query("SELECT * FROM contragent_info WHERE id = :contragentId")
    ContragentInfo getContragentById(Integer contragentId);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    List<Long> insertContragentsInBatch(List<ContragentInfo> contragent);

    @Update
    int updateContragent(ContragentInfo info);


}
