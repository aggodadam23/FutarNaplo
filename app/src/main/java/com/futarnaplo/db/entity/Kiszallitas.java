package com.futarnaplo.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "kiszallitasok",
    foreignKeys = @ForeignKey(
        entity = Muszak.class,
        parentColumns = "muszak_id",
        childColumns = "muszak_id",
        onDelete = ForeignKey.CASCADE
    ),
    indices = {@Index("muszak_id")}
)
public class Kiszallitas {

    public static final String MOD_KESZPENZ = "KESZPENZ";
    public static final String MOD_KARTYA = "KARTYA";

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "kiszallitas_id")
    private int kiszallitasId;

    @ColumnInfo(name = "muszak_id")
    private int muszakId;

    @ColumnInfo(name = "alapdij")
    private int alapdij;

    @ColumnInfo(name = "borravalo")
    private int borravalo;

    @ColumnInfo(name = "fizetesi_mod")
    private String fizetesiMod;

    @ColumnInfo(name = "idopont")
    private long idopont;

    public Kiszallitas(int muszakId, int alapdij, int borravalo, String fizetesiMod, long idopont) {
        this.muszakId = muszakId;
        this.alapdij = alapdij;
        this.borravalo = borravalo;
        this.fizetesiMod = fizetesiMod;
        this.idopont = idopont;
    }

    public int getKiszallitasId() { return kiszallitasId; }
    public void setKiszallitasId(int kiszallitasId) { this.kiszallitasId = kiszallitasId; }

    public int getMuszakId() { return muszakId; }
    public void setMuszakId(int muszakId) { this.muszakId = muszakId; }

    public int getAlapdij() { return alapdij; }
    public void setAlapdij(int alapdij) { this.alapdij = alapdij; }

    public int getBorravalo() { return borravalo; }
    public void setBorravalo(int borravalo) { this.borravalo = borravalo; }

    public String getFizetesiMod() { return fizetesiMod; }
    public void setFizetesiMod(String fizetesiMod) { this.fizetesiMod = fizetesiMod; }

    public long getIdopont() { return idopont; }
    public void setIdopont(long idopont) { this.idopont = idopont; }

    public int teljesOsszeg() {
        return alapdij + borravalo;
    }

    public boolean keszpenzesE() {
        return MOD_KESZPENZ.equals(fizetesiMod);
    }

    public boolean ervenyesE() {
        return alapdij >= 0 && borravalo >= 0 && (alapdij + borravalo) > 0;
    }
}
