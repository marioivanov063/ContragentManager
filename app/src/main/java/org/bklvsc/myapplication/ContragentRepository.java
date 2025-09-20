package org.bklvsc.myapplication;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContragentRepository extends Repository{

    public ContragentRepository(ContragentService service, Application application) {
        super(application.getApplicationContext());
    }

    public MutableLiveData<List<ContragentInfo>> getContragents() {
        MutableLiveData<List<ContragentInfo>> data = new MutableLiveData<>();
        apiService.getContragents().enqueue(new Callback<List<ContragentInfo>>() {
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
                readTaskExecutor.execute(() -> {
                    List<ContragentInfo> infos = contragentsDb.contragentDao().getFavoriteContragents();
                    data.postValue(infos);
                });
            }
        });
        return data;
    }

    public LiveData<Boolean> updateContragent(ContragentInfo contragentInfo){
        MutableLiveData<Boolean> r = new MutableLiveData<>();
        UpdateContragentRequest request = new UpdateContragentRequest(contragentInfo);
        apiService.updateContragent(request).enqueue(new Callback<Boolean>() {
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

    public LiveData<Boolean> addContragentToFavorites(ContragentInfo info){
        MutableLiveData<Boolean> isAdded = new MutableLiveData<>();
        writeTaskExecutor.execute(() ->{
            long added = contragentsDb.contragentDao().insertContragent(info);
            if(added != -1) isAdded.postValue(true);
            else isAdded.postValue(false);
        });
        return isAdded;
    }

    public LiveData<Boolean> removeContragentFromFavorites(ContragentInfo info){
        MutableLiveData<Boolean> isRemoved = new MutableLiveData<>();
        writeTaskExecutor.execute(() ->{
            int removed = contragentsDb.contragentDao().removeContragentFromFavorites(info);
            if(removed > 0) isRemoved.postValue(true);
            else isRemoved.postValue(false);
        });
        return isRemoved;
    }

    @Override
    public LiveData<String> toggleFavorite(ContragentInfo info) {
        MutableLiveData<String> toggle = new MutableLiveData<>();
        writeTaskExecutor.execute(() ->{
            ContragentInfo contragent = contragentsDb.contragentDao().getContragentById(info.getId());
            if(contragent == null) {
                long id = contragentsDb.contragentDao().insertContragent(info);
                if (id != -1) toggle.postValue("Added successfully");
                else toggle.postValue("Unable to add");
            }
            else{
                int nRemoved = contragentsDb.contragentDao().removeContragentFromFavorites(info);
                if (nRemoved > 0) toggle.postValue("Removed successfully");
                else toggle.postValue("Unable to add");
            }
        });
        return toggle;
    }
}
