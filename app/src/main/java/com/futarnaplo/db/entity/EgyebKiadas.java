package com.futarnaplo.db.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "egyeb_kiadasok",
    foreignKeys = @ForeignKey(
        entity = Jarmu.class,
        parentColumns = "jarmu_id",
        childColumns = "jarmu_id"
    ),
    indices = {@Index("jarmu_id")}
)
public class EgyebKiadas {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "kiadas_id")
    private int kiadasId;

    @ColumnInfo(name = "jarmu_id")
    private int jarmuId;

    @ColumnInfo(name = "kategoria")
    private String kategoria;

    @NonNull
    @ColumnInfo(name = "megnevezes")
    private String megnevezes;

    @ColumnInfo(name = "osszeg")
    private int osszeg;

    @ColumnInfo(name = "datum")
    private long datum;

    public EgyebKiadas(int jarmuId, String kategoria, @NonNull String megnevezes, int osszeg, long datum) {
        this.jarmuId = jarmuId;
        this.kategoria = kategoria;
        this.megnevezes = megnevezes;
        this.osszeg = osszeg;
        this.datum = datum;
    }

    public int getKiadasId() { return kiadasId; }
    public void setKiadasId(int kiadasId) { this.kiadasId = kiadasId; }

    public int getJarmuId() { return jarmuId; }
    public void setJarmuId(int jarmuId) { this.jarmuId = jarmuId; }

    public String getKategoria() { return kategoria; }
    public void setKategoria(String kategoria) { this.kategoria = kategoria; }

    @NonNull
    public String getMegnevezes() { return megnevezes; }
    public void setMegnevezes(@NonNull String megnevezes) { this.megnevezes = megnevezes; }

    public int getOsszeg() { return osszeg; }
    public void setOsszeg(int osszeg) { this.osszeg = osszeg; }

    public long getDatum() { return datum; }
    public void setDatum(long datum) { this.datum = datum; }

    public boolean ervenyesE() {
        return megnevezes != null && !megnevezes.trim().isEmpty() && osszeg > 0;
    }
}
