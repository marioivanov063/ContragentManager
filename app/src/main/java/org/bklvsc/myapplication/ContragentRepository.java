package org.bklvsc.myapplication;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import org.bklvsc.myapplication.update_contragent.ToggleFavoriteResult;
import org.bklvsc.myapplication.update_contragent.UpdateContragentResult;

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

    public UpdateContragentResult updateContragent(ContragentInfo contragentInfo){
        UpdateContragentRequest request = new UpdateContragentRequest(contragentInfo);
        try {
            Response<Boolean> response = apiService.updateContragent(request).execute();
            if(response.isSuccessful()){
                appDB.contragentDao().updateContragentInFavorites(contragentInfo);
                return UpdateContragentResult.UPDATE_SUCCESSFUL;
            }
            return UpdateContragentResult.UPDATE_FAILED;
        } catch (IOException e) {
            return UpdateContragentResult.UPDATE_FAILED;
        }
    }


    public ToggleFavoriteResult toggleFavorite(ContragentInfo info) {
        ContragentInfo contragent = appDB.contragentDao().getContragentById(info.getId());
        if(contragent == null) {
            long id = appDB.contragentDao().insertContragentInFavorites(info);
            if (id != -1) return new ToggleFavoriteResult("Added successfully");
            else return new ToggleFavoriteResult("Unable to add");
        }
        else{
            int nRemoved = appDB.contragentDao().removeContragentFromFavorites(info);
            if (nRemoved > 0)  return new ToggleFavoriteResult("Removed successfully");
            else return new ToggleFavoriteResult("Unable to add");
        }
    }
}
