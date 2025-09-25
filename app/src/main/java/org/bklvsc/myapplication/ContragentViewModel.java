package org.bklvsc.myapplication;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import org.bklvsc.myapplication.data.api.ApiClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ContragentViewModel extends AndroidViewModel {
    private final ContragentRepository repository;
    private MutableLiveData<List<ContragentInfo>> loadedContragents;
    private MutableLiveData<List<ContragentInfo>> filteredContragents;
    private MutableLiveData<String> errorFetchingContragents;
    private Handler handler;
    //represents the current state
    private MutableLiveData<Boolean> isFavoritesToggled;
    //Last filter runnable added to the queue of tasks to be executed by the main thread
    private FilterRunnable currentFilterRunnable;
    private Executor executor;


    public ContragentViewModel(Application application) {
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
        filteredContragents = new MutableLiveData<>();
        isFavoritesToggled = new MutableLiveData<>(false);
        loadedContragents = new MutableLiveData<>();
        errorFetchingContragents = new MutableLiveData<>();
        this.handler = new Handler(Looper.getMainLooper());
        this.executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<ContragentInfo>> getLoadedContragents(){
        return loadedContragents;
    }

    public LiveData<String> getErrorFetchingContragents() {
        return errorFetchingContragents;
    }

    public LiveData<Boolean> getIsFavoritesToggled() {
        return isFavoritesToggled;
    }

    public void toggleFavorites(){
        isFavoritesToggled.setValue(Boolean.FALSE.equals(isFavoritesToggled.getValue()));
        retrieveContragents();
    }

    public void retrieveContragents() {
        executor.execute(() -> {
            /*
            getContragents(true) -> retrieve favorites
            getContragents(false) -> retrieve all
             */
            //boolean fetchFavorites = onStartUp ? Boolean.TRUE.equals(isFavoritesToggled.getValue()) : Boolean.FALSE.equals(isFavoritesToggled.getValue());
            RetrieveContragentsResult res;
            if (Boolean.TRUE.equals(isFavoritesToggled.getValue()))
                res = repository.getFavoriteContragents();
            else res = repository.getAllContragents();
            if (res.getContragents() != null) loadedContragents.postValue(res.getContragents());
            else errorFetchingContragents.postValue("Unable to fetch favorites");
        });

    }


            /*RetrieveContragentsResult res =
                    repository.getContragents(onStartUp ? isFavoritesToggled.getValue() : !isFavoritesToggled.getValue());
            if(res.getError() != null){
                if(res.getError() instanceof ApiException) errorFetchingContragents.postValue(res.getError().getMessage());
                else errorFetchingContragents.postValue("Unable to fetch favorite contragents");
            }
            else {
                loadedContragents.postValue(res.getContragents());
                errorFetchingContragents.postValue("");
            }
            isFavoritesToggled.postValue(res.getFavoriteToggle());*/

            /*if(res.getContragents() != null) {
                isFavoritesToggled.postValue(res.getFavoriteToggle());
                loadedContragents.postValue(res.getContragents());
            }
            else{
                if(res.getError() instanceof IOException) errorFetchingContragents.postValue("Unable to fetch from API");
                else{
                    errorFetchingContragents.postValue("Unable to fetch from favorites");
                }
            }*/


    public LiveData<List<ContragentInfo>> getFilteredContragents() {
        return filteredContragents;
    }

    //Debouncing technique
    public void doFiltering(String newText){
        if(currentFilterRunnable != null) handler.removeCallbacks(currentFilterRunnable);
        currentFilterRunnable = new FilterRunnable(newText);
        handler.postDelayed(currentFilterRunnable, 200);
    }

    class FilterRunnable implements Runnable{
        private String name;

        public FilterRunnable(String name){
            this.name = name;
        }
        @Override
        public void run() {
            List<ContragentInfo> filteredInfo = new ArrayList<>();
            for(ContragentInfo c : Objects.requireNonNull(loadedContragents.getValue())) {
                String cName = c.getName();
                boolean v = c.getName().toLowerCase().contains(name.toLowerCase());
                if (c.getName().toLowerCase().contains(name.toLowerCase())) filteredInfo.add(c);
            }
            filteredContragents.postValue(filteredInfo);
        }
    }

}
