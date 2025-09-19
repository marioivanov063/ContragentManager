package org.bklvsc.myapplication;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ContragentService {
    @POST("GetContragents")
    Call<List<ContragentInfo>> getContragents();

    @POST("UpdateContragents")
    Call<Boolean> updateContragent(@Body UpdateContragentRequest request);
}
