package org.bklvsc.myapplication;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;

import org.bklvsc.myapplication.auth.User;
import org.bklvsc.myapplication.data.UserManager;
import org.bklvsc.myapplication.data.api.ContragentService;
import org.bklvsc.myapplication.update_contragent.ToggleFavoriteResult;
import org.bklvsc.myapplication.update_contragent.UpdateContragentRequest;
import org.bklvsc.myapplication.update_contragent.UpdateContragentResult;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import retrofit2.Response;

public class ContragentRepository extends Repository{
    private final Executor executor;
    public ContragentRepository(ContragentService service, Context context) {
        super(context);
        this.executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<ContragentInfo>> getFavoriteContragents(Integer userId){
        LiveData<List<ContragentInfo>> infos = appDB.userFavoritesDao().getUserFavorites(userId);
        return infos;
    }

    public LiveData<List<ContragentInfo>> getAllContragents() {
        /*executor.execute(() -> {
            try {
                Response<List<ContragentInfo>> response = apiService.getContragents().execute();
                List<Long> add = appDB.contragentDao().insertContragentsInBatch(response.body());
                add.forEach((v) -> Log.e("Helooooooooooooooooo", String.valueOf(v)));
            } catch (IOException e) {
                System.out.println("henlo.");
                throw new IllegalArgumentException();
                //Api not reacheable, return favorites return getFavoriteContragents();
            }
        });*/

        return appDB.contragentDao().getContragents();
    }

    public LiveData<List<ContragentInfo>> getContragentsFromDb(){
        return appDB.contragentDao().getContragents();
    }

    public void fillContragentInfo() throws IOException {
        Response<List<ContragentInfo>> response = apiService.getContragents().execute();
        List<Long> add = appDB.contragentDao().insertContragentsInBatch(response.body());
        add.forEach((v) -> Log.e("Helooooooooooooooooo", String.valueOf(v)));
    }

    public UpdateContragentResult updateContragent(ContragentInfo contragentInfo){
        UpdateContragentRequest request = new UpdateContragentRequest(contragentInfo);
        try {
            Response<Boolean> response = apiService.updateContragent(request).execute();
            if(response.isSuccessful()){
                appDB.contragentDao().updateContragent(contragentInfo);
                return UpdateContragentResult.UPDATE_SUCCESSFUL;
            }
            return UpdateContragentResult.UPDATE_FAILED;
        } catch (IOException e) {
            return UpdateContragentResult.UPDATE_FAILED;
        }
    }


    public ToggleFavoriteResult toggleFavorite(Integer userId, ContragentInfo info) {
        long id = appDB.userFavoritesDao().insertContragentInFavorites(new UserFavorites(userId, info.getId()));
        if (id != -1) return new ToggleFavoriteResult("Added successfully");
        int nRemoved = appDB.userFavoritesDao().removeContragentFromFavorites(new UserFavorites(userId, info.getId()));
        if (nRemoved > 0)  return new ToggleFavoriteResult("Removed successfully");
        else return new ToggleFavoriteResult("Unable to add");
    }
}
