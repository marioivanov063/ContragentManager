package org.bklvsc.myapplication;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public abstract class Repository {
    protected static ContragentService apiService = ApiClient.getConnection();
    protected static AppDB appDB;
    protected static Executor readTaskExecutor = Executors.newFixedThreadPool(5);
    protected  static Executor writeTaskExecutor = Executors.newSingleThreadExecutor();

    public Repository(Context context){
        appDB = AppDB.getDbInstance(context);
    }
}
