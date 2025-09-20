package org.bklvsc.myapplication;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class DetailsContragentViewModel extends AndroidViewModel {
    private ContragentRepository repository;

    public DetailsContragentViewModel(Application application){
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
    }

    public LiveData<Boolean> persistChanges(ContragentInfo info){
        return repository.updateContragent(info);
    }

    public LiveData<String> toggleFavorite(ContragentInfo info){

        return repository.toggleFavorite(info);
    }


}
