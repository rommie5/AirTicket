package com.example.airticket.Model;

public class Seat {
    public Seat(SeatStatus seatStatus, int row) {
    }

    public enum SeatStatus{
        AVAILABLE,SELECTED,UNAVAILABLE,EMPTY
    }
    
    private SeatStatus status;
    private String name;

    public SeatStatus getStatus() {
        return status;
    }

    public Seat(SeatStatus status, String name) {
        this.status = status;
        this.name = name;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}