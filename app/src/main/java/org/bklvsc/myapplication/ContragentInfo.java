package org.bklvsc.myapplication;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;
/*By implementing Parcelable you define how an object write itself into a Parcel and how to reconstruct itself
  from one.

 */
@Entity(tableName = "contragent_info")
public class ContragentInfo implements Parcelable {
    @ColumnInfo(name = "name")
    private String Name;
    @ColumnInfo(name = "phone")
    private String Phone;
    @ColumnInfo(name = "id")
    @PrimaryKey
    private int Id;
    @ColumnInfo(name = "address")
    private String Adress;
    @ColumnInfo(name = "bulstat")
    private String Bulstat;
    @ColumnInfo(name = "email")
    private String Email;
    //private boolean isFavourite;

    //Constructor called when an object is deserialized from a Parcel (called to retrieve the object)
    protected ContragentInfo(Parcel in){
        this.Name = in.readString();
        this.Email = in.readString();
        this.Phone = in.readString();
        this.Adress = in.readString();
        this.Bulstat = in.readString();
        this.Id = in.readInt();
    }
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

    @Override
    public int describeContents(){
        return 0;
    }

    /*Creates the Parcel to be sent. The order in which the properties are written matters when the passed
      object is reconstructed from the parcel
     */
    @Override
    public void writeToParcel(Parcel dest, int var2){
        dest.writeString(getName());
        dest.writeString(getEmail());
        dest.writeString(getPhone());
        dest.writeString(getAdress());
        dest.writeString(getBulstat());
        dest.writeInt(getId());
    }
    //The CREATOR is a special static field that Android uses when reconstructing your object.
    public static final Creator<ContragentInfo> CREATOR = new Creator<ContragentInfo>() {
        @Override
        public ContragentInfo createFromParcel(Parcel parcel) {
            return new ContragentInfo(parcel);
        }

        @Override
        public ContragentInfo[] newArray(int i) {
            return new ContragentInfo[i];
        }
    };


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
