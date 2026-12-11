package com.futarnaplo.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "muszakok",
    foreignKeys = @ForeignKey(
        entity = Jarmu.class,
        parentColumns = "jarmu_id",
        childColumns = "jarmu_id"
    ),
    indices = {@Index("jarmu_id")}
)
public class Muszak {

    public static final String ALLAPOT_AKTIV = "AKTIV";
    public static final String ALLAPOT_LEZART = "LEZART";

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "muszak_id")
    private int muszakId;

    @ColumnInfo(name = "jarmu_id")
    private int jarmuId;

    @ColumnInfo(name = "kezdes_ido")
    private long kezdesIdo;

    @ColumnInfo(name = "zaras_ido")
    private Long zarasIdo;

    @ColumnInfo(name = "kezdo_km")
    private double kezdoKm;

    @ColumnInfo(name = "zaro_km")
    private Double zaroKm;

    @ColumnInfo(name = "allapot")
    private String allapot;

    public Muszak(int jarmuId, long kezdesIdo, double kezdoKm) {
        this.jarmuId = jarmuId;
        this.kezdesIdo = kezdesIdo;
        this.kezdoKm = kezdoKm;
        this.allapot = ALLAPOT_AKTIV;
    }

    public int getMuszakId() { return muszakId; }
    public void setMuszakId(int muszakId) { this.muszakId = muszakId; }

    public int getJarmuId() { return jarmuId; }
    public void setJarmuId(int jarmuId) { this.jarmuId = jarmuId; }

    public long getKezdesIdo() { return kezdesIdo; }
    public void setKezdesIdo(long kezdesIdo) { this.kezdesIdo = kezdesIdo; }

    public Long getZarasIdo() { return zarasIdo; }
    public void setZarasIdo(Long zarasIdo) { this.zarasIdo = zarasIdo; }

    public double getKezdoKm() { return kezdoKm; }
    public void setKezdoKm(double kezdoKm) { this.kezdoKm = kezdoKm; }

    public Double getZaroKm() { return zaroKm; }
    public void setZaroKm(Double zaroKm) { this.zaroKm = zaroKm; }

    public String getAllapot() { return allapot; }
    public void setAllapot(String allapot) { this.allapot = allapot; }

    public double megtettTavSzamitasa() {
        if (zaroKm == null || zaroKm < kezdoKm) {
            return 0.0;
        }
        return zaroKm - kezdoKm;
    }

    public double munkaidoOraban() {
        if (zarasIdo == null || zarasIdo <= kezdesIdo) {
            return 0.0;
        }
        return (zarasIdo - kezdesIdo) / 3_600_000.0;
    }
}
