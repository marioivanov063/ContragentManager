package org.bklvsc.myapplication;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;

import org.bklvsc.myapplication.auth.User;

@Entity(
        tableName = "user_favorites",
        primaryKeys = {"userId", "contragentId"},
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "userId",
                        childColumns = "userId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = ContragentInfo.class,
                        parentColumns = "id",
                        childColumns = "contragentId",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class UserFavorites {
    @NonNull
    private Integer userId;
    @NonNull
    private Integer contragentId;

    public UserFavorites(Integer userId, Integer contragentId){
        this.userId = userId;
        this.contragentId = contragentId;
    }

    public Integer getContragentId() {
        return contragentId;
    }

    public void setContragentId(Integer contragentId) {
        this.contragentId = contragentId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
