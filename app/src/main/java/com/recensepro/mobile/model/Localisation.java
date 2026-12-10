package com.recensepro.mobile.model;

import com.google.gson.annotations.SerializedName;

public class Localisation {
    @SerializedName(value = "localisationId", alternate = {"id"})
    private Long localisationId;
    private String region;
    private String departement;
    private String arrondissement;
    private String quartier;

    public Long getLocalisationId() { return localisationId; }
    public String getRegion() { return region; }
    public String getDepartement() { return departement; }
    public String getArrondissement() { return arrondissement; }
    public String getQuartier() { return quartier; }

    @Override
    public String toString() {
        return quartier + " - " + arrondissement + " (" + region + ")";
    }
}
