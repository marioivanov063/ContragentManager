package org.bklvsc.myapplication;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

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
