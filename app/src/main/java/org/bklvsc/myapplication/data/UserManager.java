package org.bklvsc.myapplication.data;

import org.bklvsc.myapplication.auth.User;

public final class UserManager {
    private User user;
    private static volatile UserManager userInstance;

    public static UserManager getManager(){
        if(userInstance == null){
            synchronized (UserManager.class){
                if(userInstance == null)
                    userInstance = new UserManager();
            }
        }
        return userInstance;
    }

    public void setUser(User user){
        this.user = user;
    }

    public User getUser(){
        return user;
    }
}
