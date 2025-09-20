package org.bklvsc.myapplication;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public abstract class Repository {
    protected static ContragentService apiService = ApiClient.getConnection();
    protected static ContragentsDb contragentsDb;
    protected static Executor readTaskExecutor = Executors.newFixedThreadPool(5);
    protected  static Executor writeTaskExecutor = Executors.newSingleThreadExecutor();

    public Repository(Context context){
        contragentsDb = ContragentsDb.getDbInstance(context);
    }

    public abstract MutableLiveData<List<ContragentInfo>> getContragents();
    public abstract LiveData<Boolean> updateContragent(ContragentInfo contragentInfo);
    public abstract LiveData<String> toggleFavorite(ContragentInfo info);
}
