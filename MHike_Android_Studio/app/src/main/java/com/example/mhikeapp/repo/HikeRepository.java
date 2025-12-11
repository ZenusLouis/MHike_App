package com.example.mhikeapp.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.mhikeapp.data.dao.HikeDao;
import com.example.mhikeapp.data.db.AppDatabase;
import com.example.mhikeapp.data.entities.HikeEntity;

import java.util.List;

public class HikeRepository {
    private final HikeDao dao;

    public HikeRepository(Context ctx) {
        dao = AppDatabase.get(ctx).hikeDao();
    }

    public LiveData<List<HikeEntity>> list() {
        return dao.list();
    }

    public long insert(HikeEntity e) {
        return dao.insert(e);
    }

    public void update(HikeEntity e) {
        dao.update(e);
    }

    public void delete(HikeEntity e) {
        dao.delete(e);
    }

    public void deleteAll() {
        dao.deleteAll();
    }

    public HikeEntity byId(long id) {
        return dao.byId(id);
    }

    public List<HikeEntity> search(String name, String loc, Double min, String date) {
        return dao.search(name, loc, min, date);
    }
}