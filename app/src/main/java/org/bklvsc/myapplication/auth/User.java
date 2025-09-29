package org.bklvsc.myapplication.auth;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Data class that captures user information for logged in users retrieved from LoginRepository
 */
@Entity(tableName = "user")
public final class User {
    @PrimaryKey(autoGenerate = true)
    private Integer userId;
    private String username;
    private String password;

    //Used by activity
    public User(Integer userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = PasswordUtils.hashPassword(password);
    }

    public Integer getUserId() {return userId;}

    public String getUsername() {return username;}

    public String getPassword(){return password;}
}