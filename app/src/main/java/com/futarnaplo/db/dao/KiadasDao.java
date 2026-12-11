package com.futarnaplo.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.futarnaplo.db.entity.EgyebKiadas;
import com.futarnaplo.db.entity.Tankolas;

import java.util.List;

@Dao
public interface KiadasDao {

    @Insert
    long tankolasMent(Tankolas tankolas);

    @Update
    void tankolasModosit(Tankolas tankolas);

    @Query("DELETE FROM tankolasok WHERE tankolas_id = :id")
    void tankolasTorol(int id);

    @Query("SELECT * FROM tankolasok WHERE datum BETWEEN :tol AND :ig ORDER BY datum DESC")
    LiveData<List<Tankolas>> listazTankolasok(long tol, long ig);

    @Query("SELECT * FROM tankolasok ORDER BY datum DESC LIMIT 1")
    Tankolas utolsoTankolas();

    @Insert
    long szervizMent(EgyebKiadas kiadas);

    @Update
    void szervizModosit(EgyebKiadas kiadas);

    @Query("DELETE FROM egyeb_kiadasok WHERE kiadas_id = :id")
    void kiadasTorol(int id);

    @Query("SELECT * FROM egyeb_kiadasok WHERE datum BETWEEN :tol AND :ig ORDER BY datum DESC")
    LiveData<List<EgyebKiadas>> listazEgyebKiadasok(long tol, long ig);
}
