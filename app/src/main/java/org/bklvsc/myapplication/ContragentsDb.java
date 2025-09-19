package org.bklvsc.myapplication;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/*@Database(entities = {ContragentInfo.class}, version = 1)*/
public abstract class ContragentsDb extends RoomDatabase {
    public abstract ContragentDao contragentDao();
    private static ContragentsDb DB_INSTANCE;

    public static ContragentsDb getDbInstance(Context context){
        if(DB_INSTANCE == null)
            DB_INSTANCE = Room.databaseBuilder(context, ContragentsDb.class, "Favorites_db").build();
        return DB_INSTANCE;
    }
}
