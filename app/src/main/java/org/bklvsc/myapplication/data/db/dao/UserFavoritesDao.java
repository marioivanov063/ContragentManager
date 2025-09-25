package org.bklvsc.myapplication.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import org.bklvsc.myapplication.ContragentInfo;
import org.bklvsc.myapplication.UserFavorites;

import java.util.List;

@Dao
public interface UserFavoritesDao {
    @Query("SELECT * FROM contragent_info AS c LEFT JOIN user_favorites AS uf ON c.id = uf.contragentId WHERE uf.userId = :userId")
    public LiveData<List<ContragentInfo>> getUserFavorites(Integer userId);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insertContragentInFavorites(UserFavorites row);

    @Delete
    int removeContragentFromFavorites(UserFavorites row);
}
