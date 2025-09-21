package org.bklvsc.myapplication.auth;

import androidx.room.Entity;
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

    public User(Integer userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    public Integer getUserId() {return userId;}

    public void hashPassword(){
        password = PasswordUtils.hashPassword(this.password);
    }

    public String getUsername() {return username;}

    protected String getPassword(){return password;}

    protected void setUserId(Integer userId){this.userId = userId;}

    protected void setPassword(String password) {this.password = password;}

    protected void setUsername(String username) {this.username = username;}
}