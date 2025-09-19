package org.bklvsc.myapplication;

import android.app.Application;
import android.widget.Toast;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContragentRepository {
    private final ContragentService service;

    public ContragentRepository(ContragentService service, Application application) {
        this.service = service;
    }

    public MutableLiveData<List<ContragentInfo>> getContragents() {
        MutableLiveData<List<ContragentInfo>> data = new MutableLiveData<>();
        service.getContragents().enqueue(new Callback<List<ContragentInfo>>() {
            @Override
            public void onResponse(Call<List<ContragentInfo>> call, Response<List<ContragentInfo>> response) {
                if(response.isSuccessful()) {
                    List<ContragentInfo> contragents = response.body();
                    //contragents.forEach(contragentInfo -> Log.d("Contragent", contragentInfo.toString()));
                    data.postValue(contragents);
                }
            }
            @Override
            public void onFailure(Call<List<ContragentInfo>> call, Throwable t) {
                data.postValue(Collections.emptyList());
            }
        });
        return data;
    }

    public LiveData<Boolean> updateContragent(ContragentInfo contragentInfo){
        MutableLiveData<Boolean> r = new MutableLiveData<>();
        UpdateContragentRequest request = new UpdateContragentRequest(contragentInfo);
        service.updateContragent(request).enqueue(new Callback<Boolean>() {
             @Override
             public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                 if(response.isSuccessful()) r.postValue(true);
             }
             @Override
             public void onFailure(Call<Boolean> call, Throwable t) {
                 r.postValue(false);
             }
         });
        return r;
    }
}
