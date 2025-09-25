package org.bklvsc.myapplication.update_contragent;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import org.bklvsc.myapplication.ApiClient;
import org.bklvsc.myapplication.ContragentInfo;
import org.bklvsc.myapplication.ContragentRepository;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class DetailsContragentViewModel extends AndroidViewModel {
    private ContragentRepository repository;
    private MutableLiveData<String> updateResult;
    private MutableLiveData<String> toggleFavoriteResult;
    private Executor executor;

    public DetailsContragentViewModel(Application application){
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
        this.executor = Executors.newSingleThreadExecutor();
        this.updateResult = new MutableLiveData<>();
        this.toggleFavoriteResult = new MutableLiveData<>();
    }

    public MutableLiveData<String> getToggleFavoriteResult() {
        return toggleFavoriteResult;
    }

    public MutableLiveData<String> getUpdateResult() {
        return updateResult;
    }

    public void persistChanges(ContragentInfo info){
        executor.execute(() -> {
            UpdateContragentResult result = repository.updateContragent(info);
            updateResult.postValue(result.getMessage());
        });
    }

    public void toggleFavorite(ContragentInfo info){
        executor.execute(() -> {
            ToggleFavoriteResult res = repository.toggleFavorite(info);
            toggleFavoriteResult.postValue(res.getMessage());
        });
    }


}
