package org.bklvsc.myapplication.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import org.bklvsc.myapplication.ContragentInfo;
import org.bklvsc.myapplication.UserFavorites;
import org.bklvsc.myapplication.auth.User;
import org.bklvsc.myapplication.auth.UserDao;
import org.bklvsc.myapplication.data.db.dao.UserFavoritesDao;
import org.bklvsc.myapplication.update_contragent.ContragentDao;

@Database(entities = {ContragentInfo.class, User.class, UserFavorites.class}, version = 2)
public abstract class AppDB extends RoomDatabase {
    public abstract ContragentDao contragentDao();
    public abstract UserDao userDao();
    public abstract UserFavoritesDao userFavoritesDao();
    private volatile static AppDB DB_INSTANCE;

    public static AppDB getDbInstance(Context context){
        if(DB_INSTANCE == null) {
            synchronized(AppDB.class){
                if(DB_INSTANCE == null)
                    DB_INSTANCE = Room
                            .databaseBuilder(context, AppDB.class, "Favorites_db")
                            .fallbackToDestructiveMigration()
                            .build();
            }
        }
        return DB_INSTANCE;
    }
}
