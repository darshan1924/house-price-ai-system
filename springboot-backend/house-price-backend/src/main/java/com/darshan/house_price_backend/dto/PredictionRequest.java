package com.darshan.house_price_backend.dto;

public class PredictionRequest {
    private String location;
    private double total_sqft;
    private int bath;
    private int balcony;
    private int bedrooms;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getTotal_sqft() {
        return total_sqft;
    }

    public void setTotal_sqft(double total_sqft) {
        this.total_sqft = total_sqft;
    }

    public int getBath() {
        return bath;
    }

    public void setBath(int bath) {
        this.bath = bath;
    }

    public int getBalcony() {
        return balcony;
    }

    public void setBalcony(int balcony) {
        this.balcony = balcony;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

}
