package org.bklvsc.myapplication;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ContragentViewModel extends AndroidViewModel {
    private final ContragentRepository repository;
    private LiveData<List<ContragentInfo>> allContragents;
    MutableLiveData<List<ContragentInfo>> filteredContragents;

    public ContragentViewModel(Application application) {
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
        filteredContragents = new MutableLiveData<>();
    }

    public LiveData<List<ContragentInfo>> getAllContragents(){
        allContragents = repository.getContragents();
        return allContragents;
    }

    public void filterContragents(String name){
        List<ContragentInfo> filteredInfo = new ArrayList<>();
        for(ContragentInfo c : Objects.requireNonNull(allContragents.getValue())) {
            String cName = c.getName();
            boolean v = c.getName().toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT));
            if (c.getName().toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))) filteredInfo.add(c);
        }
        filteredContragents.postValue(filteredInfo);
    }

}
