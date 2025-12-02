package com.example;

public class Komfort extends Csomag {
    private double munkadijSzorzo; 
    private int kritikusPercek;

    /**
     * Konstruktor: Létrehozza a Komfort csomag objektumot.
     * Beállítja az alapértelmezett 50%-os munkadíj szorzót és a 60 perces kritikus időt.
     */
    public Komfort() {
        super("Komfort");
    }

    @Override
    public double kedvezmenySzamit(int alkatreszkoltseg, int ora, int oraber) {
        int osszesPerc = ora * 60; 
        double teljesMunkadij = (double) ora * oraber;
        double teljesAr=teljesMunkadij+alkatreszkoltseg;
        double kedvezmeny = 0;
        
        if (osszesPerc > kritikusPercek) {
            kedvezmeny = teljesMunkadij * munkadijSzorzo;
        }
        
        return teljesAr-kedvezmeny;
    }

    public void setMunkadijSzorzo(double munkadijSzorzo) {
        this.munkadijSzorzo = munkadijSzorzo;
    }

    public void setKritikusPercek(int kritikusPercek) {
        this.kritikusPercek = kritikusPercek;
    }

    public double getMunkadijSzorzo() {
        return munkadijSzorzo;
    }

    public int getKritikusPercek() {
        return kritikusPercek;
    }
}