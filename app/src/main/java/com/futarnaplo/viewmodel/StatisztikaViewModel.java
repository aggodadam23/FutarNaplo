package com.futarnaplo.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.futarnaplo.db.entity.EgyebKiadas;
import com.futarnaplo.db.entity.Kiszallitas;
import com.futarnaplo.db.entity.Muszak;
import com.futarnaplo.db.entity.Tankolas;
import com.futarnaplo.model.ElozmenyElem;
import com.futarnaplo.model.IdoszakOsszesito;
import com.futarnaplo.repository.FutarRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StatisztikaViewModel extends AndroidViewModel {

    private final FutarRepository repository;

    public StatisztikaViewModel(@NonNull Application application) {
        super(application);
        this.repository = new FutarRepository(application);
    }

    public IdoszakOsszesito osszesit(List<Muszak> muszakok, List<Kiszallitas> kiszallitasok,
                                     List<Tankolas> tankolasok, List<EgyebKiadas> egyebKiadasok) {
        int brutto = 0;
        int kpJatt = 0;
        int kartyaJatt = 0;
        int kiadas = 0;
        double km = 0.0;
        double orak = 0.0;

        if (kiszallitasok != null) {
            for (Kiszallitas k : kiszallitasok) {
                brutto += k.teljesOsszeg();
                if (k.keszpenzesE()) {
                    kpJatt += k.getBorravalo();
                } else {
                    kartyaJatt += k.getBorravalo();
                }
            }
        }
        if (tankolasok != null) {
            for (Tankolas t : tankolasok) {
                kiadas += t.getVegosszeg();
            }
        }
        if (egyebKiadasok != null) {
            for (EgyebKiadas e : egyebKiadasok) {
                kiadas += e.getOsszeg();
            }
        }
        if (muszakok != null) {
            for (Muszak m : muszakok) {
                km += m.megtettTavSzamitasa();
                orak += m.munkaidoOraban();
            }
        }

        int cimszam = (kiszallitasok != null) ? kiszallitasok.size() : 0;
        return new IdoszakOsszesito(cimszam, brutto, kpJatt, kartyaJatt, kiadas, km, orak);
    }

    public List<ElozmenyElem> elozmenyekOsszefesulese(List<Kiszallitas> kiszallitasok,
                                                      List<Tankolas> tankolasok,
                                                      List<EgyebKiadas> egyebKiadasok) {
        List<ElozmenyElem> lista = new ArrayList<>();
        if (kiszallitasok != null) {
            for (Kiszallitas k : kiszallitasok) {
                lista.add(new ElozmenyElem(k.getKiszallitasId(), ElozmenyElem.Tipus.BEVETEL,
                        k.getIdopont(), "Kiszállítás (" + k.getFizetesiMod() + ")", k.teljesOsszeg()));
            }
        }
        if (tankolasok != null) {
            for (Tankolas t : tankolasok) {
                lista.add(new ElozmenyElem(t.getTankolasId(), ElozmenyElem.Tipus.TANKOLAS,
                        t.getDatum(), "Tankolás (" + t.getLiter() + " l)", -t.getVegosszeg()));
            }
        }
        if (egyebKiadasok != null) {
            for (EgyebKiadas e : egyebKiadasok) {
                lista.add(new ElozmenyElem(e.getKiadasId(), ElozmenyElem.Tipus.SZERVIZ,
                        e.getDatum(), e.getMegnevezes(), -e.getOsszeg()));
            }
        }
        Collections.sort(lista);
        return lista;
    }

    public void tetelModosit(Kiszallitas kiszallitas) {
        if (kiszallitas != null && kiszallitas.ervenyesE()) {
            repository.kiszallitasModositasa(kiszallitas);
        }
    }

    public void tetelTorol(int kiszallitasId) {
        repository.kiszallitasTorlese(kiszallitasId);
    }
}
