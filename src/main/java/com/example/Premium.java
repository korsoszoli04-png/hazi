package com.example;

public class Premium extends Csomag {
    
    private double vegosszegKedv; 

    /**
     * Konstruktor: Létrehozza a Prémium csomag objektumot.
     * Meghívja az ősosztály (Csomag) konstruktorát a név beállításához.
     */
    public Premium() {
        super("Prémium"); 
    }

    /**
     * Kiszámítja a kedvezménnyel csökkentett fizetendő végösszeget.
     * * A Prémium logika szerint a kedvezményt a teljes, bruttó összegre alkalmazza.
     * @param alkatreszkoltseg A bejegyzés alkatrészköltsége.
     * @param ora Az elvégzett munka órában.
     * @param oraber A fix óradíj.
     * @return A kedvezmény levonása utáni nettó fizetendő végösszeg (double).
     */
    @Override
    public double kedvezmenySzamit(int alketreszkoltseg, int ora, int oraber) {
        double teljesAr=(double) (alketreszkoltseg+ora*oraber);
        return teljesAr * (1-vegosszegKedv);
    }
    /**
     * Beállítja a végösszeg kedvezmény szorzóját.
     * @param vegosszegKedv Az új kedvezmény mértéke (double, pl. 0.20).
     */
    public void setVegosszegKedv(double vegosszegKedv) {
        this.vegosszegKedv = vegosszegKedv;
    }

    /**
     * Lekéri a végösszeg kedvezmény aktuális szorzóját.
     * @return A kedvezmény aktuális mértéke (double).
     */
    public double getVegosszegKedv() {
        return vegosszegKedv;
    }
}