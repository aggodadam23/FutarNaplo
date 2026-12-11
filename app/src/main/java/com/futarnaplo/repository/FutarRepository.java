package com.futarnaplo.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.futarnaplo.db.AppDatabase;
import com.futarnaplo.db.entity.EgyebKiadas;
import com.futarnaplo.db.entity.Jarmu;
import com.futarnaplo.db.entity.Kiszallitas;
import com.futarnaplo.db.entity.Muszak;
import com.futarnaplo.db.entity.Tankolas;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FutarRepository {

    private final AppDatabase db;
    private final ExecutorService executor;

    public FutarRepository(Context context) {
        this.db = AppDatabase.getInstance(context);
        this.executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<Jarmu> aktivJarmuLekerese() {
        return db.jarmuDao().aktivLeker();
    }

    public void jarmuMentese(Jarmu jarmu) {
        executor.execute(() -> db.jarmuDao().mentes(jarmu));
    }

    public LiveData<Muszak> aktivMuszakLekerese() {
        return db.muszakDao().aktivMuszak();
    }

    public void muszakInditasa(Muszak muszak) {
        executor.execute(() -> db.muszakDao().indit(muszak));
    }

    // Tranzakcios muszakzaras: muszak lezarasa + jarmu km frissitese egyben
    public void muszakLezarasaTranzakcioban(Muszak muszak, double zaroKm) {
        executor.execute(() -> db.runInTransaction(() -> {
            muszak.setZaroKm(zaroKm);
            muszak.setZarasIdo(System.currentTimeMillis());
            muszak.setAllapot(Muszak.ALLAPOT_LEZART);
            db.muszakDao().lezar(muszak);
            db.jarmuDao().frissitKm(muszak.getJarmuId(), zaroKm);
        }));
    }

    public void uresMuszakTorlese(int muszakId) {
        executor.execute(() -> db.muszakDao().torol(muszakId));
    }

    public void kiszallitasMentese(Kiszallitas kiszallitas) {
        executor.execute(() -> db.kiszallitasDao().beszur(kiszallitas));
    }

    public void kiszallitasModositasa(Kiszallitas kiszallitas) {
        executor.execute(() -> db.kiszallitasDao().modosit(kiszallitas));
    }

    public void kiszallitasTorlese(int id) {
        executor.execute(() -> db.kiszallitasDao().torol(id));
    }

    public void tankolasMentese(Tankolas tankolas) {
        executor.execute(() -> db.runInTransaction(() -> {
            db.kiadasDao().tankolasMent(tankolas);
            db.jarmuDao().frissitKm(tankolas.getJarmuId(), tankolas.getKmAllas());
        }));
    }

    public void egyebKiadasMentese(EgyebKiadas kiadas) {
        executor.execute(() -> db.kiadasDao().szervizMent(kiadas));
    }

    public LiveData<List<Muszak>> muszakokIdoszakban(long tol, long ig) {
        return db.muszakDao().listazIdoszakban(tol, ig);
    }

    public LiveData<List<Kiszallitas>> kiszallitasokIdoszakban(long tol, long ig) {
        return db.kiszallitasDao().listazIdoszakban(tol, ig);
    }

    public LiveData<List<Tankolas>> tankolasokIdoszakban(long tol, long ig) {
        return db.kiadasDao().listazTankolasok(tol, ig);
    }

    public LiveData<List<EgyebKiadas>> egyebKiadasokIdoszakban(long tol, long ig) {
        return db.kiadasDao().listazEgyebKiadasok(tol, ig);
    }
}
