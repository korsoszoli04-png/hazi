package com.example;

public class Ugyfel {
    private String nev;
    private String cim;
    private String rendszam;
    private Csomag csomag;
    private String marka;

    /**
     * Konstruktor az Ugyfel objektum létrehozására az összes szükséges adattal.
     * @param nev Az ügyfél teljes neve.
     * @param cim Az ügyfél címe.
     * @param rendszam A jármű rendszáma (kulcs).
     * @param csomag A járműhöz rendelt Csomag objektum.
     * @param marka A jármű márkája.
     */
public Ugyfel(String nev, String cim, String rendszam, Csomag csomag, String marka) {
        this.nev = nev;
        this.cim = cim;
        this.rendszam = rendszam;
        this.csomag = csomag;
        this.marka = marka;
    }

    /**
     * Paraméter nélküli konstruktor. 
     */
    public Ugyfel(){}

    /**
     * @return Az ügyfél nevét adja vissza.
     */
    public String getNev() {
        return nev;
    }

    /**
     * @return Az ügyfél címét adja vissza.
     */
    public String getCim() {
        return cim;
    }

    /**
     * @return A jármű rendszámát adja vissza.
     */
    public String getRendszam() {
        return rendszam;
    }

    /**
     * @return A járműhöz rendelt szervizcsomag objektumot adja vissza.
     */
    public Csomag getCsomag() {
        return csomag;
    }

    /**
     * @return A jármű márkáját adja vissza.
     */
    public String getMarka() {
        return marka;
    }
}