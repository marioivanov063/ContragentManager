package org.bklvsc.myapplication;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

public class ContragentInfo {
    @SerializedName("Name")
    private String Name;
    @SerializedName("Phone")
    private String Phone;
    @SerializedName("Id")
    private int Id;
    @SerializedName("Adress")
    private String Adress;
    @SerializedName("Bulstat")
    private String Bulstat;
    @SerializedName("Email")
    private String Email;
    //private boolean isFavourite;



    public ContragentInfo(String address, String phone, String name, int id, String email, String bulstat) {
        Adress = address;
        Phone = phone;
        Name = name;
        Id = id;
        Email = email;
        Bulstat = bulstat;
        //isFavourite = false;
    }

    public ContragentInfo() {}


    public String getAdress() {
        return Adress;
    }

    public void setAdress(String adress) {
        Adress = adress;
    }

    public String getBulstat() {
        return Bulstat;
    }

    public void setBulstat(String bulstat) {
        Bulstat = bulstat;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }


    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }

    /*public boolean isFavourite() {
        return isFavourite;
    }

    public void setFavourite(boolean favourite) {
        isFavourite = favourite;
    }*/

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    @Override
    public String toString() {
        return "ContragentInfo{" +
                "Adress='" + Adress + '\'' +
                ", Name='" + Name + '\'' +
                ", Phone='" + Phone + '\'' +
                ", Id='" + Id + '\'' +
                ", Bulstat='" + Bulstat + '\'' +
                ", Email='" + Email + '\'' +
                '}';
    }
}
