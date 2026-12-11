package com.futarnaplo.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.futarnaplo.db.entity.EgyebKiadas;
import com.futarnaplo.db.entity.Jarmu;
import com.futarnaplo.db.entity.Tankolas;
import com.futarnaplo.repository.FutarRepository;

public class KiadasViewModel extends AndroidViewModel {

    private final FutarRepository repository;

    public KiadasViewModel(@NonNull Application application) {
        super(application);
        this.repository = new FutarRepository(application);
    }

    public boolean jarmuMent(Jarmu jarmu) {
        if (jarmu == null || !jarmu.adatokErvenyesekE()) {
            return false;
        }
        repository.jarmuMentese(jarmu);
        return true;
    }

    public int vegosszegSzamitas(double liter, double egysegar) {
        if (liter <= 0 || egysegar <= 0) {
            return 0;
        }
        return (int) Math.round(liter * egysegar);
    }

    public boolean tankolasMent(int jarmuId, double liter, int vegosszeg, double kmAllas) {
        Tankolas t = new Tankolas(jarmuId, System.currentTimeMillis(), liter, vegosszeg, kmAllas);
        if (!t.ervenyesE()) {
            return false;
        }
        repository.tankolasMentese(t);
        return true;
    }

    public boolean szervizMent(int jarmuId, String kategoria, String megnevezes, int osszeg, long datum) {
        EgyebKiadas ek = new EgyebKiadas(jarmuId, kategoria, megnevezes, osszeg, datum);
        if (!ek.ervenyesE()) {
            return false;
        }
        repository.egyebKiadasMentese(ek);
        return true;
    }
}
