package com.recensepro.mobile.model;

public class RegionCountResponse {
    private String region;
    private long nombrePersonnes;

    public RegionCountResponse() { }

    public RegionCountResponse(String region, long nombrePersonnes) {
        this.region = region;
        this.nombrePersonnes = nombrePersonnes;
    }

    public String getRegion() { return region; }
    public long getNombrePersonnes() { return nombrePersonnes; }
}
