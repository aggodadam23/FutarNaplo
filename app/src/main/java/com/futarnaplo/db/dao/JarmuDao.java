package com.futarnaplo.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.futarnaplo.db.entity.Jarmu;

@Dao
public interface JarmuDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long mentes(Jarmu jarmu);

    @Query("UPDATE jarmuvek SET aktualis_km = :ujKm WHERE jarmu_id = :jarmuId")
    void frissitKm(int jarmuId, double ujKm);

    @Query("SELECT * FROM jarmuvek ORDER BY jarmu_id DESC LIMIT 1")
    LiveData<Jarmu> aktivLeker();

    @Query("SELECT * FROM jarmuvek ORDER BY jarmu_id DESC LIMIT 1")
    Jarmu aktivLekerSzinkron();
}
