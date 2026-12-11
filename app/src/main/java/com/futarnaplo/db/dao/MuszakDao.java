package com.futarnaplo.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.futarnaplo.db.entity.Muszak;

import java.util.List;

@Dao
public interface MuszakDao {

    @Insert
    long indit(Muszak muszak);

    @Update
    void lezar(Muszak muszak);

    @Query("SELECT * FROM muszakok WHERE allapot = 'AKTIV' LIMIT 1")
    LiveData<Muszak> aktivMuszak();

    @Query("SELECT * FROM muszakok WHERE allapot = 'AKTIV' LIMIT 1")
    Muszak aktivMuszakSzinkron();

    @Query("DELETE FROM muszakok WHERE muszak_id = :muszakId")
    void torol(int muszakId);

    @Query("SELECT * FROM muszakok WHERE allapot = 'LEZART' AND kezdes_ido BETWEEN :tol AND :ig ORDER BY kezdes_ido DESC")
    LiveData<List<Muszak>> listazIdoszakban(long tol, long ig);
}
