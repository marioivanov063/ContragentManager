package org.bklvsc.myapplication;

import static java.lang.Boolean.FALSE;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import org.bklvsc.myapplication.data.ConnectivityLiveData;
import org.bklvsc.myapplication.data.UserManager;
import org.bklvsc.myapplication.data.api.ApiClient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ContragentViewModel extends AndroidViewModel {
    private final ContragentRepository repository;
    private LiveData<List<ContragentInfo>> loadedContragents;
    private MutableLiveData<List<ContragentInfo>> filteredContragents;
    private MutableLiveData<String> errorFetchingContragents;
    private Handler handler;
    //Last filter runnable added to the queue of tasks to be executed by the main thread
    private FilterRunnable currentFilterRunnable;
    private Executor executor;
    private UserManager userManager;
    //represents the current state
    private MutableLiveData<Boolean> isFavoritesToggled;
    private ConnectivityLiveData isOnline;
    private MediatorLiveData<Boolean> toggle;


    public ConnectivityLiveData getConnectivity() {
        return isOnline;
    }

    public ContragentViewModel(Application application) {
        super(application);
        repository = new ContragentRepository(ApiClient.getConnection(), application);
        filteredContragents = new MutableLiveData<>();
        isFavoritesToggled = new MutableLiveData<>(false);
        errorFetchingContragents = new MutableLiveData<>();
        handler = new Handler(Looper.getMainLooper());
        executor = Executors.newSingleThreadExecutor();
        userManager = UserManager.getManager();
        isOnline = new ConnectivityLiveData(application.getApplicationContext());
        toggle = new MediatorLiveData<>();
        setUpInitialToggleState();
        loadedContragents = retrieveContragents();
    }

    public LiveData<String> getUsername(){
        return new MutableLiveData<>(userManager.getUser().getUsername());
    }

    public LiveData<List<ContragentInfo>> getLoadedContragents(){
        return loadedContragents;
    }

    public LiveData<String> getErrorFetchingContragents() {
        return errorFetchingContragents;
    }

    public LiveData<List<ContragentInfo>> getFilteredContragents() {
        return filteredContragents;
    }

    public LiveData<Boolean> getIsFavoritesToggled() {
        return isFavoritesToggled;
    }

    public MediatorLiveData<Boolean> getToggle() {
        return toggle;
    }

    private void computeToggleState(){
        boolean v = Boolean.FALSE.equals(isOnline.getValue()) || Boolean.TRUE.equals(isFavoritesToggled.getValue());
        toggle.setValue(v);
    }

    private void setUpInitialToggleState() {
        //The callback passed to the addSource method will be executed every time a change in the source occurs
        toggle.addSource(isFavoritesToggled, (v) -> computeToggleState());
        toggle.addSource(isOnline, (v) -> computeToggleState());
    }

    private LiveData<List<ContragentInfo>> retrieveContragents() {
        /*Triggered each time the mediator changes value
          Transforms the live data input, coming from the user toggling (toggleFavorite())
          and the connection of the phone to internet (isOnline) into LiveData<List<ContragentInfo>>.
          Using the MediatorLiveData<Boolean> allows us to add different sources of LiveData and have callbacks
          react to that state changes. Each time the sources are changed, the computeToggleState and here we set
          the value of the mediator. Here with Transformations.switchMap how will the transformation from LiveData<Boolean>.
          to LiveData<List<ContragentInfo>> occur.
          For this case we map true -> favorite contragents, false -> get all contragents
         */
        return Transformations.switchMap(toggle, (toggle) -> {
            if(toggle) return repository.getFavoriteContragents(userManager.getUser().getUserId());
            else return getAllContragents();
        });
    }

    private LiveData<List<ContragentInfo>> getAllContragents(){
        executor.execute(() -> {
            try {
                repository.fillContragentInfo();
            } catch (IOException e) {
                errorFetchingContragents.postValue("Couldn't connect to api");
            }
        });
        return repository.getContragentsFromDb();
    }

    public void toggleFavorites(){
        isFavoritesToggled.setValue(FALSE.equals(isFavoritesToggled.getValue()));
        //retrieveContragents();
    }

    //Debouncing technique
    public void doFiltering(String newText){
        if(currentFilterRunnable != null) handler.removeCallbacks(currentFilterRunnable);
        currentFilterRunnable = new FilterRunnable(newText);
        handler.postDelayed(currentFilterRunnable, 200);
    }

    class FilterRunnable implements Runnable{
        private String name;

        public FilterRunnable(String name){
            this.name = name;
        }
        @Override
        public void run() {
            List<ContragentInfo> filteredInfo = new ArrayList<>();
            for(ContragentInfo c : Objects.requireNonNull(loadedContragents.getValue())) {
                String cName = c.getName();
                boolean v = c.getName().toLowerCase().contains(name.toLowerCase());
                if (c.getName().toLowerCase().contains(name.toLowerCase())) filteredInfo.add(c);
            }
            filteredContragents.postValue(filteredInfo);
        }
    }

    public void logout(){
        userManager.setUser(null);
    }

}
