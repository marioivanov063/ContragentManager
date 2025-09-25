package org.bklvsc.myapplication.data.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import org.bklvsc.myapplication.auth.User;

@Dao
public interface UserDao {
    @Query("SELECT * FROM user WHERE username = :username")
    User getUserByUsername(String username);

    @Query("SELECT * FROM user WHERE username = :username and password = :password")
    User getUserByUsernameAndPassword(String username, String password);

    @Insert
    long addUser(User user);
}
