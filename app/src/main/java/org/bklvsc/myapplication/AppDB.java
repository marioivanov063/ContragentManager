package org.bklvsc.myapplication;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import org.bklvsc.myapplication.auth.User;
import org.bklvsc.myapplication.auth.UserDao;

@Database(entities = {ContragentInfo.class, User.class}, version = 2)
public abstract class AppDB extends RoomDatabase {
    public abstract ContragentDao contragentDao();
    public abstract UserDao userDao();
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
