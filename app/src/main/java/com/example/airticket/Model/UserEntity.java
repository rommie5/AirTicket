package com.example.airticket.Model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "local_users")
public class UserEntity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private String email;
    private String passwordHash;
    private boolean isSynced;

    // Standard constructor for your SignUp configuration mapping
    public UserEntity(String name, String email, String passwordHash, boolean isSynced) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.isSynced = isSynced;
    }

    // Getters and Setters matching Room naming standards exactly
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public boolean isSynced() {
        return isSynced;
    }

    public void setSynced(boolean synced) {
        this.isSynced = synced;
    }
}