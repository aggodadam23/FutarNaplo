package com.futarnaplo.model;

public class ElozmenyElem implements Comparable<ElozmenyElem> {

    public enum Tipus {
        BEVETEL,
        TANKOLAS,
        SZERVIZ
    }

    private final int eredetiId;
    private final Tipus tipus;
    private final long datum;
    private final String leiras;
    private final int osszeg;

    public ElozmenyElem(int eredetiId, Tipus tipus, long datum, String leiras, int osszeg) {
        this.eredetiId = eredetiId;
        this.tipus = tipus;
        this.datum = datum;
        this.leiras = leiras;
        this.osszeg = osszeg;
    }

    public int getEredetiId() { return eredetiId; }
    public Tipus getTipus() { return tipus; }
    public long getDatum() { return datum; }
    public String getLeiras() { return leiras; }
    public int getOsszeg() { return osszeg; }

    @Override
    public int compareTo(ElozmenyElem masik) {
        return Long.compare(masik.datum, this.datum); // legfrissebb elol
    }
}
