package org.bklvsc.myapplication.auth;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import org.bklvsc.myapplication.AppDB;
import org.bklvsc.myapplication.Repository;

public class AuthRepository extends Repository {

    public AuthRepository(Context context) {
        super(context);
    }

    public RegisterState register(User user){
        User u = appDB.userDao().getUserByUsername(user.getUsername());
        if(u != null) return RegisterState.USER_ALREADY_REGISTERED; //User already registered
        user.hashPassword();
        long res = appDB.userDao().addUser(user);
        if(res != -1) return RegisterState.SUCCESS;
        return RegisterState.ERROR;
    }

    public LoginState login(User user){
        String hashedPassword = PasswordUtils.hashPassword(user.getPassword());
        User u = appDB.userDao().getUserByUsernameAndPassword(user.getUsername(), hashedPassword);
        if(u == null) return LoginState.BAD_CREDENTIALS;
        return LoginState.SUCCESS; //User found
    }
}
