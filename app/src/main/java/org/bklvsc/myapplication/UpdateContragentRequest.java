package org.bklvsc.myapplication;

import com.google.gson.annotations.SerializedName;

public class UpdateContragentRequest {
    @SerializedName("contragent")
    private ContragentInfo info;

    public UpdateContragentRequest(ContragentInfo info) {
        this.info = info;
    }

    public ContragentInfo getInfo() {
        return info;
    }

    public void setInfo(ContragentInfo info) {
        this.info = info;
    }
}
