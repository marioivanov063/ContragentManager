package org.bklvsc.myapplication;

import android.content.Context;

import org.bklvsc.myapplication.data.api.ApiClient;
import org.bklvsc.myapplication.data.api.ContragentService;
import org.bklvsc.myapplication.data.db.AppDB;

public abstract class Repository {
    protected static ContragentService apiService;
    protected static AppDB appDB;

    public Repository(Context context){
        appDB = AppDB.getDbInstance(context);
        apiService = ApiClient.getConnection();
    }
}
