package org.bklvsc.myapplication.data.api;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private Retrofit connection;
    private HttpLoggingInterceptor interceptor;
    private static ApiClient apiClient;
    private ApiClient(){
        interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder().addInterceptor(interceptor).build();
        connection = new Retrofit.Builder()
                .baseUrl("http://178.254.232.4:2727/TradeServices.svc/")
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build();
    }

    public static ContragentService getConnection(){
        if(apiClient == null) apiClient = new ApiClient();
        return apiClient.connection.create(ContragentService.class);

    }
}
