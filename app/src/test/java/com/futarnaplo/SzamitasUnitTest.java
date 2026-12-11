package com.futarnaplo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.futarnaplo.db.entity.Jarmu;
import com.futarnaplo.db.entity.Kiszallitas;
import com.futarnaplo.model.IdoszakOsszesito;
import com.futarnaplo.util.CsvExportalo;

import org.junit.Test;

import java.util.Collections;

public class SzamitasUnitTest {

    @Test
    public void tesztNettoOraberSzamitas() {
        IdoszakOsszesito ossz = new IdoszakOsszesito(12, 18400, 2700, 500, 4150, 64.0, 4.0);
        assertEquals(14250, ossz.getNettoNyereseg());
        assertEquals(3562.5, ossz.nettoOraberKiszamitasa(), 0.01);
    }

    @Test
    public void tesztNullaOranalNincsNullavalOsztas() {
        IdoszakOsszesito ures = new IdoszakOsszesito(0, 0, 0, 0, 0, 0.0, 0.0);
        assertEquals(0.0, ures.nettoOraberKiszamitasa(), 0.001);
    }

    @Test
    public void tesztKmKoltsegBecsles() {
        Jarmu ibiza = new Jarmu("Seat Ibiza 1.4 TDI", "Dizel", 5.5, 301200, true);
        int koltseg = ibiza.kmKoltsegBecsles(60.0, 619.0);
        assertEquals(2043, koltseg);
    }

    @Test
    public void tesztHibasKiszallitasValidacio() {
        Kiszallitas ures = new Kiszallitas(1, 0, 0, Kiszallitas.MOD_KESZPENZ, System.currentTimeMillis());
        assertFalse(ures.ervenyesE());

        Kiszallitas csakJatt = new Kiszallitas(1, 0, 500, Kiszallitas.MOD_KESZPENZ, System.currentTimeMillis());
        assertTrue(csakJatt.ervenyesE());
    }

    @Test
    public void tesztCsvFejlecEsBom() {
        CsvExportalo exp = new CsvExportalo();
        String csv = exp.csvSzovegGeneralasa(Collections.emptyList());
        assertTrue(csv.startsWith("\uFEFFDatum;Tipus;Leiras;Osszeg_Ft"));
    }
}
