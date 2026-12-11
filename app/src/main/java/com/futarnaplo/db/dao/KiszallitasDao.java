package com.futarnaplo.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.futarnaplo.db.entity.Kiszallitas;

import java.util.List;

@Dao
public interface KiszallitasDao {

    @Insert
    long beszur(Kiszallitas kiszallitas);

    @Update
    void modosit(Kiszallitas kiszallitas);

    @Query("DELETE FROM kiszallitasok WHERE kiszallitas_id = :id")
    void torol(int id);

    @Query("SELECT * FROM kiszallitasok WHERE muszak_id = :muszakId ORDER BY idopont DESC")
    LiveData<List<Kiszallitas>> listaz(int muszakId);

    @Query("SELECT * FROM kiszallitasok WHERE idopont BETWEEN :tol AND :ig ORDER BY idopont DESC")
    LiveData<List<Kiszallitas>> listazIdoszakban(long tol, long ig);
}
