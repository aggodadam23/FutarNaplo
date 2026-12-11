package com.futarnaplo.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "tankolasok",
    foreignKeys = @ForeignKey(
        entity = Jarmu.class,
        parentColumns = "jarmu_id",
        childColumns = "jarmu_id"
    ),
    indices = {@Index("jarmu_id")}
)
public class Tankolas {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "tankolas_id")
    private int tankolasId;

    @ColumnInfo(name = "jarmu_id")
    private int jarmuId;

    @ColumnInfo(name = "datum")
    private long datum;

    @ColumnInfo(name = "liter")
    private double liter;

    @ColumnInfo(name = "vegosszeg")
    private int vegosszeg;

    @ColumnInfo(name = "km_allas")
    private double kmAllas;

    public Tankolas(int jarmuId, long datum, double liter, int vegosszeg, double kmAllas) {
        this.jarmuId = jarmuId;
        this.datum = datum;
        this.liter = liter;
        this.vegosszeg = vegosszeg;
        this.kmAllas = kmAllas;
    }

    public int getTankolasId() { return tankolasId; }
    public void setTankolasId(int tankolasId) { this.tankolasId = tankolasId; }

    public int getJarmuId() { return jarmuId; }
    public void setJarmuId(int jarmuId) { this.jarmuId = jarmuId; }

    public long getDatum() { return datum; }
    public void setDatum(long datum) { this.datum = datum; }

    public double getLiter() { return liter; }
    public void setLiter(double liter) { this.liter = liter; }

    public int getVegosszeg() { return vegosszeg; }
    public void setVegosszeg(int vegosszeg) { this.vegosszeg = vegosszeg; }

    public double getKmAllas() { return kmAllas; }
    public void setKmAllas(double kmAllas) { this.kmAllas = kmAllas; }

    public double literArLekerese() {
        if (liter <= 0) {
            return 0.0;
        }
        return vegosszeg / liter;
    }

    public boolean ervenyesE() {
        return liter > 0 && vegosszeg > 0 && kmAllas >= 0;
    }
}
