package org.bklvsc.myapplication.auth;

import android.content.Context;

import org.bklvsc.myapplication.Repository;
import org.bklvsc.myapplication.data.UserManager;

public class AuthRepository extends Repository {

    public AuthRepository(Context context) {
        super(context);
    }

    public RegisterState register(User user){
        User u = appDB.userDao().getUserByUsername(user.getUsername());
        if(u != null) return RegisterState.USER_ALREADY_REGISTERED; //User already registered
        long res = appDB.userDao().addUser(user);
        if(res != -1) return RegisterState.SUCCESS;
        return RegisterState.ERROR;
    }

    public LoginState login(User user, UserManager manager){
        User u = appDB.userDao().getUserByUsernameAndPassword(user.getUsername(), user.getPassword());
        if(u == null) return LoginState.BAD_CREDENTIALS;
        manager.setUser(u);
        return LoginState.SUCCESS; //User found
    }
}
