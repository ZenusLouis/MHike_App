package com.example.mhikeapp.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Index;

@Entity(tableName = "observations", indices = {@Index("hikeId")})
public class ObservationEntity {
    @PrimaryKey(autoGenerate = true) public long id;
    public long hikeId;
    public String text;
    public String time;
    public String comments;
    public String photoUri;
}