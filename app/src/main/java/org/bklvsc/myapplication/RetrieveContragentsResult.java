package org.bklvsc.myapplication;

import java.util.List;

public class RetrieveContragentsResult {
    private List<ContragentInfo> contragent;
    private Throwable error;
    private boolean favorites;

    public RetrieveContragentsResult(List<ContragentInfo> contragent, boolean favorites) {
        this.contragent = contragent;
        this.favorites = favorites;
    }

    public RetrieveContragentsResult(Throwable error, boolean favorite){
        this.error = error;
        this.favorites = favorite;
    }

    public List<ContragentInfo> getContragents() {
        return contragent;
    }

    public Throwable getError() {
        return error;
    }

    public boolean getFavoriteToggle() {
        return favorites;
    }
}
