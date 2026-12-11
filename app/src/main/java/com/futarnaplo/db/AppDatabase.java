package com.futarnaplo.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.futarnaplo.db.dao.JarmuDao;
import com.futarnaplo.db.dao.KiadasDao;
import com.futarnaplo.db.dao.KiszallitasDao;
import com.futarnaplo.db.dao.MuszakDao;
import com.futarnaplo.db.entity.EgyebKiadas;
import com.futarnaplo.db.entity.Jarmu;
import com.futarnaplo.db.entity.Kiszallitas;
import com.futarnaplo.db.entity.Muszak;
import com.futarnaplo.db.entity.Tankolas;

@Database(
    entities = {Jarmu.class, Muszak.class, Kiszallitas.class, Tankolas.class, EgyebKiadas.class},
    version = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract JarmuDao jarmuDao();
    public abstract MuszakDao muszakDao();
    public abstract KiszallitasDao kiszallitasDao();
    public abstract KiadasDao kiadasDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "futarnaplo_db"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
