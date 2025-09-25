package org.bklvsc.myapplication.update_contragent;

import com.google.gson.annotations.SerializedName;

import org.bklvsc.myapplication.ContragentInfo;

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
