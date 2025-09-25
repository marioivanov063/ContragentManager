package org.bklvsc.myapplication.auth;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UserDao {
    @Query("SELECT * FROM user WHERE username = :username")
    User getUserByUsername(String username);

    @Query("SELECT * FROM user WHERE username = :username and password = :password")
    User getUserByUsernameAndPassword(String username, String password);

    @Insert
    long addUser(User user);
}
