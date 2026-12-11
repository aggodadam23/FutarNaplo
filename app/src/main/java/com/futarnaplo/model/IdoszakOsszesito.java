package com.futarnaplo.model;

public class IdoszakOsszesito {

    private int cimszam;
    private int bruttoBevetel;
    private int keszpenzesJatt;
    private int kartyasJatt;
    private int osszesKiadas;
    private double megtettKm;
    private double ledolgozottOrak;

    public IdoszakOsszesito(int cimszam, int bruttoBevetel, int keszpenzesJatt,
                            int kartyasJatt, int osszesKiadas, double megtettKm,
                            double ledolgozottOrak) {
        this.cimszam = cimszam;
        this.bruttoBevetel = bruttoBevetel;
        this.keszpenzesJatt = keszpenzesJatt;
        this.kartyasJatt = kartyasJatt;
        this.osszesKiadas = osszesKiadas;
        this.megtettKm = megtettKm;
        this.ledolgozottOrak = ledolgozottOrak;
    }

    public int getCimszam() { return cimszam; }
    public int getBruttoBevetel() { return bruttoBevetel; }
    public int getKeszpenzesJatt() { return keszpenzesJatt; }
    public int getKartyasJatt() { return kartyasJatt; }
    public int getOsszesKiadas() { return osszesKiadas; }
    public double getMegtettKm() { return megtettKm; }
    public double getLedolgozottOrak() { return ledolgozottOrak; }

    public int getNettoNyereseg() {
        return bruttoBevetel - osszesKiadas;
    }

    public double nettoOraberKiszamitasa() {
        if (ledolgozottOrak <= 0.0) {
            return 0.0;
        }
        double nyers = getNettoNyereseg() / ledolgozottOrak;
        return Math.round(nyers * 100.0) / 100.0;
    }
}
