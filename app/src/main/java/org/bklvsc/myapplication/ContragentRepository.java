package org.bklvsc.myapplication;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContragentRepository extends Repository{

    public ContragentRepository(ContragentService service, Application application) {
        super(application.getApplicationContext());
    }

    private RetrieveContragentsResult getFavoriteContragents(){
        try {
            List<ContragentInfo> infos = appDB.contragentDao().getFavoriteContragents();
            RetrieveContragentsResult res = new RetrieveContragentsResult(infos, true);
            return res;
        }catch (Exception e){
            return new RetrieveContragentsResult(e, true);
        }
    }

    private RetrieveContragentsResult getAllContragents() throws IOException, ApiException {
        Response<List<ContragentInfo>> response = apiService.getContragents().execute();
        if(!response.isSuccessful()){
            if(response.errorBody() != null) throw new ApiException(response.errorBody().string());
            else throw new ApiException("Could not connect to api");
        }
        return new RetrieveContragentsResult(response.body(), false);
    }

    //For main activity
    public RetrieveContragentsResult getContragents(boolean favorites) {
        RetrieveContragentsResult res;
        if (favorites){
            res = getFavoriteContragents();
            return res;
        }
        try {
            res = getAllContragents();
        } catch (IOException e) {
            res = getFavoriteContragents();
        }catch (ApiException a){
            res = new RetrieveContragentsResult(a, false);
        }
        return res;
        /*apiService.getContragents().enqueue(new Callback<List<ContragentInfo>>() {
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
                    List<ContragentInfo> infos = appDB.contragentDao().getFavoriteContragents();
                    data.postValue(infos);
                });
            }
        });*/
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


    public LiveData<String> toggleFavorite(ContragentInfo info) {
        MutableLiveData<String> toggle = new MutableLiveData<>();
        writeTaskExecutor.execute(() ->{
            ContragentInfo contragent = appDB.contragentDao().getContragentById(info.getId());
            if(contragent == null) {
                long id = appDB.contragentDao().insertContragentInFavorites(info);
                if (id != -1) toggle.postValue("Added successfully");
                else toggle.postValue("Unable to add");
            }
            else{
                int nRemoved = appDB.contragentDao().removeContragentFromFavorites(info);
                if (nRemoved > 0) toggle.postValue("Removed successfully");
                else toggle.postValue("Unable to remove");
            }
        });
        return toggle;
    }
}
