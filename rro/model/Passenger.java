package com.klu.rro.model;

import java.time.LocalDate;

public class Passenger {
    private String id;
    private String name;
    private int age;
    private String berthPreference;
    private String status;
    private LocalDate trainDate;   

    public Passenger(String id, String name, int age,
                     String pref, LocalDate trainDate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.berthPreference = pref;
        this.trainDate = trainDate;
        this.status = "WL";
    }

    public int getAge() { return age; }
    public LocalDate getTrainDate() { return trainDate; }
    public String getId() { return id; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getBerthPreference() { return berthPreference; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + status + ") Date: " + trainDate;
    }
}