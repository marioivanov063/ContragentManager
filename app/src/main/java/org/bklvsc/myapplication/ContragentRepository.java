package org.bklvsc.myapplication;

import android.app.Application;

import org.bklvsc.myapplication.data.api.ContragentService;
import org.bklvsc.myapplication.update_contragent.ToggleFavoriteResult;
import org.bklvsc.myapplication.update_contragent.UpdateContragentRequest;
import org.bklvsc.myapplication.update_contragent.UpdateContragentResult;

import java.io.IOException;
import java.util.List;

import retrofit2.Response;

public class ContragentRepository extends Repository{

    public ContragentRepository(ContragentService service, Application application) {
        super(application.getApplicationContext());
    }

    public RetrieveContragentsResult getFavoriteContragents(){
        try {
            List<ContragentInfo> infos = appDB.contragentDao().getFavoriteContragents();
            RetrieveContragentsResult res = new RetrieveContragentsResult(infos, true);
            return res;
        }catch (Exception e){
            return new RetrieveContragentsResult(e, true);
        }
    }

    public RetrieveContragentsResult getAllContragents(){
        Response<List<ContragentInfo>> response = null;
        try {
            response = apiService.getContragents().execute();
            if(!response.isSuccessful()) return new RetrieveContragentsResult(new ApiException(String.valueOf(response.code())), false);
        } catch (IOException e) {
            return new RetrieveContragentsResult(e,false);
        }
        return new RetrieveContragentsResult(response.body(), false);
    }

    //For main activity
    /*public RetrieveContragentsResult getContragents(boolean favorites) {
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
        });
    }*/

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
