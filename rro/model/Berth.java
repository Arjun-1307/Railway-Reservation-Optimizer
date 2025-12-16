package com.klu.rro.model;

public class Berth {
    private String berthId;  // B1, B2
    private String type;     // LB/UB/SL/SU
    private boolean occupied;
    private Passenger occupant;

    public Berth(String id, String type) {
        this.berthId = id;
        this.type = type;
        this.occupied = false;
    }

    public boolean isAvailable() {
        return !occupied;
    }

    public void assign(Passenger p) {
        this.occupied = true;
        this.occupant = p;
    }

    public void free() {
        this.occupied = false;
        this.occupant = null;
    }

    public String getType() { return type; }
    public Passenger getOccupant() { return occupant; }
    public String getBerthId() { return berthId; }

	public void setBerthId(String berthId) {
		this.berthId = berthId;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setOccupant(Passenger occupant) {
		this.occupant = occupant;
	}
    
}