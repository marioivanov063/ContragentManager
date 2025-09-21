package org.bklvsc.myapplication.auth;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class LoginViewModel extends AndroidViewModel {
    private AuthRepository repository;
    private MutableLiveData<RegisterState> registerState;
    private MutableLiveData<LoginState> loginState;
    private final Executor executor;

    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.repository = new AuthRepository(application.getApplicationContext());
        this.executor = Executors.newSingleThreadExecutor();
        registerState = new MutableLiveData<>();
        loginState = new MutableLiveData<>();
    }

    public void login(User user){
        executor.execute(() -> {
            if(!isUserValid(user)) {
                loginState.postValue(LoginState.BAD_CREDENTIALS);
                return;
            }
            loginState.postValue(repository.login(user));
        });
    }

    private boolean isUserValid(User user) {
        String username = user.getUsername().trim();
        String password = user.getPassword().trim();
        return !username.isEmpty() && !password.isEmpty();
    }

    public LiveData<LoginState> getLoginState() {
        return loginState;
    }

    public LiveData<RegisterState> getRegisterState() {
        return registerState;
    }

    public void register(User user){
        executor.execute(() -> {
            if(!isUserValid(user)){
                registerState.postValue(RegisterState.INVALID_USERNAME_PASSWORD);
                return;
            }
            registerState.postValue(repository.register(user));
        });
    }
}
