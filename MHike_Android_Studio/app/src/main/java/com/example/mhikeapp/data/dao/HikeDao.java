package com.example.mhikeapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.example.mhikeapp.data.entities.HikeEntity;
import java.util.List;

@Dao
public interface HikeDao {
    @Query("SELECT * FROM hikes ORDER BY date DESC") LiveData<List<HikeEntity>> list();
    @Query("SELECT * FROM hikes WHERE id=:id LIMIT 1") HikeEntity byId(long id);
    @Insert long insert(HikeEntity h);
    @Update void update(HikeEntity h);
    @Delete void delete(HikeEntity h);
    @Query("DELETE FROM hikes") void deleteAll();
    @Query("SELECT * FROM hikes WHERE (:name IS NULL OR name LIKE '%'||:name||'%') AND (:location IS NULL OR location LIKE '%'||:location||'%') AND (:minLen IS NULL OR lengthKm >= :minLen) AND (:date IS NULL OR date = :date) ORDER BY date DESC")
    List<HikeEntity> search(String name, String location, Double minLen, String date);
}