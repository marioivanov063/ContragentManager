package org.bklvsc.myapplication.data;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;

import androidx.lifecycle.LiveData;

public class ConnectivityLiveData extends LiveData<Boolean> {
    private final ConnectivityManager connectivityManager;
    private final ConnectivityManager.NetworkCallback networkCallback =
            new ConnectivityManager.NetworkCallback() {
                @Override
                public void onAvailable(Network network) {
                    postValue(true);
                }

                @Override
                public void onLost(Network network) {
                    postValue(false);
                }
            };

    public ConnectivityLiveData(Context context) {
        connectivityManager = (ConnectivityManager)
                context.getSystemService(Context.CONNECTIVITY_SERVICE);
    }

    @Override
    protected void onActive() {
        super.onActive();
        NetworkRequest request = new NetworkRequest.Builder().build();
        connectivityManager.registerNetworkCallback(request, networkCallback);
        // set initial state
        NetworkCapabilities caps = connectivityManager.getNetworkCapabilities(
                connectivityManager.getActiveNetwork());
        postValue(caps != null &&
                caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET));
    }

    @Override
    protected void onInactive() {
        super.onInactive();
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
