package org.bklvsc.myapplication;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ContragentViewModel extends AndroidViewModel {
    private final ContragentRepository repository;
    private MutableLiveData<List<ContragentInfo>> allContragents;
    private MutableLiveData<List<ContragentInfo>> filteredContragents;
    private Handler handler;
    //Last filter runnable added to the queue of tasks executed by the main thread
    private FilterRunnable currentFilterRunnable;
    private Executor executor;


    public ContragentViewModel(Application application) {
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
        filteredContragents = new MutableLiveData<>();
        allContragents = new MutableLiveData<>();
        this.handler = new Handler(Looper.getMainLooper());
        this.executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<ContragentInfo>> getAllContragents(){
        return allContragents;
    }

    public void retrieveAllContragents(){
        executor.execute(() -> allContragents.postValue(repository.getContragents()));
    }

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
            for(ContragentInfo c : Objects.requireNonNull(allContragents.getValue())) {
                String cName = c.getName();
                boolean v = c.getName().toLowerCase().contains(name.toLowerCase());
                if (c.getName().toLowerCase().contains(name.toLowerCase())) filteredInfo.add(c);
            }
            filteredContragents.postValue(filteredInfo);
        }
    }

}
