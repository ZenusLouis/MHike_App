package com.example.mhikeapp.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.mhikeapp.data.dao.ObservationDao;
import com.example.mhikeapp.data.db.AppDatabase;
import com.example.mhikeapp.data.entities.ObservationEntity;

import java.util.List;

public class ObservationRepository {
    private final ObservationDao dao;

    public ObservationRepository(Context ctx) {
        dao = AppDatabase.get(ctx).observationDao();
    }

    public LiveData<List<ObservationEntity>> forHike(long hid) {
        return dao.forHike(hid);
    }

    public long insert(ObservationEntity e) {
        return dao.insert(e);
    }

    public void update(ObservationEntity e) {
        dao.update(e);
    }

    public void delete(ObservationEntity e) {
        dao.delete(e);
    }

    public void deleteForHike(long hid) {
        dao.deleteForHike(hid);
    }

    public ObservationEntity byId(long id) {
        return dao.byId(id);
    }
}