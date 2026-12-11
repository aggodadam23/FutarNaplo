package com.futarnaplo.db.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "jarmuvek")
public class Jarmu {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "jarmu_id")
    private int jarmuId;

    @NonNull
    @ColumnInfo(name = "megnevezes")
    private String megnevezes;

    @ColumnInfo(name = "uzemanyag_tipus")
    private String uzemanyagTipus;

    @ColumnInfo(name = "atlag_fogyasztas")
    private double atlagFogyasztas;

    @ColumnInfo(name = "aktualis_km")
    private double aktualisKm;

    @ColumnInfo(name = "motoros_e")
    private boolean motorosE;

    public Jarmu(@NonNull String megnevezes, String uzemanyagTipus,
                 double atlagFogyasztas, double aktualisKm, boolean motorosE) {
        this.megnevezes = megnevezes;
        this.uzemanyagTipus = uzemanyagTipus;
        this.atlagFogyasztas = atlagFogyasztas;
        this.aktualisKm = aktualisKm;
        this.motorosE = motorosE;
    }

    public int getJarmuId() { return jarmuId; }
    public void setJarmuId(int jarmuId) { this.jarmuId = jarmuId; }

    @NonNull
    public String getMegnevezes() { return megnevezes; }
    public void setMegnevezes(@NonNull String megnevezes) { this.megnevezes = megnevezes; }

    public String getUzemanyagTipus() { return uzemanyagTipus; }
    public void setUzemanyagTipus(String uzemanyagTipus) { this.uzemanyagTipus = uzemanyagTipus; }

    public double getAtlagFogyasztas() { return atlagFogyasztas; }
    public void setAtlagFogyasztas(double atlagFogyasztas) { this.atlagFogyasztas = atlagFogyasztas; }

    public double getAktualisKm() { return aktualisKm; }
    public void setAktualisKm(double aktualisKm) { this.aktualisKm = aktualisKm; }

    public boolean isMotorosE() { return motorosE; }
    public void setMotorosE(boolean motorosE) { this.motorosE = motorosE; }

    public int kmKoltsegBecsles(double megtettKm, double literAr) {
        if (!motorosE || megtettKm <= 0 || atlagFogyasztas <= 0 || literAr <= 0) {
            return 0;
        }
        return (int) Math.round((megtettKm / 100.0) * atlagFogyasztas * literAr);
    }

    public boolean adatokErvenyesekE() {
        if (megnevezes == null || megnevezes.trim().isEmpty()) {
            return false;
        }
        if (motorosE) {
            return atlagFogyasztas > 0 && aktualisKm >= 0;
        }
        return true;
    }
}
