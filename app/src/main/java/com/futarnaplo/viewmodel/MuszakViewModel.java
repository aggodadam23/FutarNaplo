package com.futarnaplo.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.futarnaplo.db.entity.Jarmu;
import com.futarnaplo.db.entity.Kiszallitas;
import com.futarnaplo.db.entity.Muszak;
import com.futarnaplo.repository.FutarRepository;

public class MuszakViewModel extends AndroidViewModel {

    private final FutarRepository repository;

    public MuszakViewModel(@NonNull Application application) {
        super(application);
        this.repository = new FutarRepository(application);
    }

    public LiveData<Muszak> getAktivMuszak() {
        return repository.aktivMuszakLekerese();
    }

    public LiveData<Jarmu> getAktivJarmu() {
        return repository.aktivJarmuLekerese();
    }

    public boolean muszakIndit(int jarmuId, double kezdoKm, double elozoKm) {
        if (kezdoKm < elozoKm) {
            return false; // hibas km allas jelzese a View fele
        }
        Muszak uj = new Muszak(jarmuId, System.currentTimeMillis(), kezdoKm);
        repository.muszakInditasa(uj);
        return true;
    }

    public boolean cimMent(int muszakId, int alapdij, int borravalo, String fizetesiMod) {
        Kiszallitas k = new Kiszallitas(muszakId, alapdij, borravalo, fizetesiMod, System.currentTimeMillis());
        if (!k.ervenyesE()) {
            return false;
        }
        repository.kiszallitasMentese(k);
        return true;
    }

    public boolean muszakLezar(Muszak aktivMuszak, double zaroKm) {
        if (aktivMuszak == null || zaroKm < aktivMuszak.getKezdoKm()) {
            return false;
        }
        repository.muszakLezarasaTranzakcioban(aktivMuszak, zaroKm);
        return true;
    }

    public void uresMuszakTorol(int muszakId) {
        repository.uresMuszakTorlese(muszakId);
    }
}
