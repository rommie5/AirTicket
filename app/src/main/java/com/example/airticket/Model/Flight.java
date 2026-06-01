package com.example.airticket.Model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Flight implements Serializable {

    @SerializedName("id")
    private int id;

    @SerializedName("airlineLogo")
    private String airlineLogo;

    @SerializedName("airlineName")
    private String airlineName;

    @SerializedName("arriveTime")
    private String arriveTime;

    @SerializedName("classSeat")
    private String classSeat;

    @SerializedName("date")
    private String date;

    @SerializedName("from")
    private String from;

    @SerializedName("fromShort")
    private String fromShort;

    @SerializedName("numberSeat")
    private int numberSeat;

    @SerializedName("price")
    private double price;

    @SerializedName("reservedSeats")
    private String reservedSeats;

    @SerializedName("time")
    private String time;

    @SerializedName("to")
    private String to;

    @SerializedName("toShort")
    private String toShort;

    private String passenger;

    public Flight() {
    }

    public int getId() {
        return id;
    }

    public String getAirlineLogo() {
        return airlineLogo != null ? airlineLogo : "";
    }

    public String getAirlineName() {
        return airlineName != null ? airlineName : "";
    }

    public String getArriveTime() {
        return arriveTime != null ? arriveTime : "";
    }

    public String getClassSeat() {
        return classSeat != null ? classSeat : "";
    }

    public String getDate() {
        return date != null ? date : "";
    }

    public String getFrom() {
        return from != null ? from : "";
    }

    public String getFromShort() {
        return fromShort != null ? fromShort : "";
    }

    public int getNumberSeat() {
        return numberSeat;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getReservedSeats() {
        return reservedSeats != null ? reservedSeats : "";
    }

    public String getTime() {
        return time != null ? time : "";
    }

    public String getTo() {
        return to != null ? to : "";
    }

    public String getToShort() {
        return toShort != null ? toShort : "";
    }

    public String getPassenger() {
        return passenger;
    }

    public void setPassenger(String passenger) {
        this.passenger = passenger;
    }
}