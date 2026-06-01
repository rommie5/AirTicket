package com.example.airticket.Model;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

public class Location {
    @SerializedName("Id")
    private int id;

    @SerializedName("Name")
    private String name;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @NonNull
    @Override
    public String toString() {
        return name;
    }
}