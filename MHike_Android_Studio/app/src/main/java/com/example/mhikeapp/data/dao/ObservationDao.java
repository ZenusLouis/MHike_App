package com.example.mhikeapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.example.mhikeapp.data.entities.ObservationEntity;
import java.util.List;

@Dao
public interface ObservationDao {
    @Query("SELECT * FROM observations WHERE hikeId=:hid ORDER BY time DESC")
    LiveData<List<ObservationEntity>> forHike(long hid);
    @Query("SELECT * FROM observations WHERE id=:id LIMIT 1")
    ObservationEntity byId(long id);
    @Insert long insert(ObservationEntity o);
    @Update void update(ObservationEntity o);
    @Delete void delete(ObservationEntity o);
    @Query("DELETE FROM observations WHERE hikeId=:hid")
    void deleteForHike(long hid);
}