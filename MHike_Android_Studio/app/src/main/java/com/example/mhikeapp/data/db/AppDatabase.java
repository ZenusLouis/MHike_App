package com.example.mhikeapp.data.db;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.mhikeapp.data.dao.HikeDao;
import com.example.mhikeapp.data.dao.ObservationDao;
import com.example.mhikeapp.data.entities.HikeEntity;
import com.example.mhikeapp.data.entities.ObservationEntity;

import java.util.concurrent.Executors;

@Database(entities = {HikeEntity.class, ObservationEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract HikeDao hikeDao();

    public abstract ObservationDao observationDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase get(Context ctx) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(), AppDatabase.class, "mhike.db")
                            .fallbackToDestructiveMigration()
                            .addCallback(new Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    Executors.newSingleThreadExecutor().execute(() -> {
                                        HikeEntity h1 = new HikeEntity();
                                        h1.name = "Snowdon";
                                        h1.location = "Wales, UK";
                                        h1.date = "2025-10-24";
                                        h1.parking = true;
                                        h1.lengthKm = 10.5;
                                        h1.difficulty = "Moderate";
                                        h1.description = "Classic route.";
                                        h1.altitudeGainM = 850;
                                        h1.groupSize = 4;
                                        HikeEntity h2 = new HikeEntity();
                                        h2.name = "Ben Nevis";
                                        h2.location = "Scotland, UK";
                                        h2.date = "2025-11-02";
                                        h2.parking = true;
                                        h2.lengthKm = 15.8;
                                        h2.difficulty = "Hard";
                                        h2.description = "Summit attempt.";
                                        h2.altitudeGainM = 1350;
                                        h2.groupSize = 2;
                                        AppDatabase dbi = get(ctx);
                                        dbi.hikeDao().insert(h1);
                                        dbi.hikeDao().insert(h2);
                                    });
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}