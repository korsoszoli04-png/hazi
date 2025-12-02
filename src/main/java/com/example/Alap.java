package com.example;

public class Alap extends Csomag {
    private double alkatreszKedv;

    /**
     * Konstruktor: Létrehozza az Alap csomag objektumot.
     * Meghívja az ősosztály (Csomag) konstruktorát a név ("Alap") beállításához.
     */
    public Alap(){
        super("Alap");
    }

    /**
     * Kiszámítja a kedvezménnyel csökkentett fizetendő végösszeget.
     * Az Alap logika szerint a kedvezményt CSAK az alkatrészköltségre alkalmazza.
     * @param alkatreszkoltseg A bejegyzés alkatrészköltsége.
     * @param ora Az elvégzett munka órában.
     * @param oraber A fix óradíj.
     * @return A kedvezmény levonása utáni nettó fizetendő végösszeg (double).
     */
    @Override
    public double kedvezmenySzamit(int alkatreszkoltseg, int ora, int oraber) {
        return alkatreszkoltseg * (1-alkatreszKedv)+ora*oraber;
    }

    /**
     * Beállítja az alkatrész kedvezmény szorzóját.
     * @param a Az új kedvezmény mértéke (double, pl. 0.05).
     */
    public void setAlkatreszKedv(double a){
        this.alkatreszKedv=a;
    }

    /**
     * Lekéri az alkatrész kedvezmény aktuális szorzóját.
     * @return A kedvezmény aktuális mértéke (double).
     */
    public double getAlapkedv(){
        return alkatreszKedv;
    }

}