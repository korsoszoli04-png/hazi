package com.example;

public class Komfort extends Csomag {
    private double munkadijSzorzo; 
    private int kritikusPercek;

    /**
     * Konstruktor: Létrehozza a Komfort csomag objektumot.
     */
    public Komfort() {
        super("Komfort");
    }

    /**
     * Kiszámítja a kedvezménnyel csökkentett fizetendő végösszeget.
     * A kedvezményt a teljes munkadíjra alkalmazza, ha az meghaladja a kritikus perceket.
     * * @param alkatreszkoltseg A bejegyzés alkatrészköltsége.
     * @param ora Az elvégzett munka órában.
     * @param oraber A fix óradíj.
     * @return A kedvezmény levonása utáni nettó fizetendő végösszeg (double).
     */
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

    /**
     * Beállítja a munkadíj kedvezmény szorzóját.
     * @param munkadijSzorzo Az új szorzó (double, pl. 0.50).
     */
    public void setMunkadijSzorzo(double munkadijSzorzo) {
        this.munkadijSzorzo = munkadijSzorzo;
    }

    /**
     * Beállítja a kritikus perceket, ami után a kedvezmény érvénybe lép.
     * @param kritikusPercek Az új kritikus idő (int, percben).
     */
    public void setKritikusPercek(int kritikusPercek) {
        this.kritikusPercek = kritikusPercek;
    }

    /**
     * Lekéri a munkadíj kedvezmény aktuális szorzóját.
     * @return A kedvezmény aktuális mértéke (double).
     */
    public double getMunkadijSzorzo() {
        return munkadijSzorzo;
    }

    /**
     * Lekéri a kritikus percek aktuális értékét.
     * @return A kritikus idő (int, percben).
     */
    public int getKritikusPercek() {
        return kritikusPercek;
    }
}