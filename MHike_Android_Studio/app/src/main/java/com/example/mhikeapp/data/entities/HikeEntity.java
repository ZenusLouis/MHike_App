package com.example.mhikeapp.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "hikes")
public class HikeEntity {
    @PrimaryKey(autoGenerate = true) public long id;
    public String name;
    public String location;
    public String date;
    public boolean parking;
    public double lengthKm;
    public String difficulty;
    public String description;
    public Integer altitudeGainM;
    public Integer groupSize;
}