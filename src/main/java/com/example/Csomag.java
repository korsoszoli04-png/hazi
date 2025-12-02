package com.example;

public abstract class Csomag {
    
    public static Alap ALAP;
    public static Komfort KOMFORT;
    public static Premium PREMIUM;
    
    /**
     * Statikus inicializációs blokk: Létrehozza a három csomag egyetlen példányát, 
     * és beállítja az alapértelmezett kedvezményi rátákat (pl. 5%, 50%, 15%).
     * Ez fut le egyszer, az osztály betöltésekor.
     */
    static {
        ALAP = new Alap();
        KOMFORT = new Komfort();
        PREMIUM = new Premium();
        
        ALAP.setAlkatreszKedv(0.05);
        KOMFORT.setMunkadijSzorzo(0.50);
        KOMFORT.setKritikusPercek(60);
        PREMIUM.setVegosszegKedv(0.15);
    }
    
    protected String nev;

    /**
     * Konstruktor a Csomag objektum létrehozására és nevének beállítására.
     * @param n A csomag neve.
     */
    public Csomag(String n){
        this.nev = n;
    }

    /**
     * Paraméter nélküli konstruktor. 
     */
    public Csomag(){}

    /**
     * Kiszámítja a kedvezménnyel csökkentett fizetendő végösszeget.
     * Ez egy absztrakt metódus, amit minden leszármazott osztálynak egyedileg kell megvalósítania.
     * @param alkatreszkoltseg A bejegyzés alkatrészköltsége.
     * @param ora Az elvégzett munka órában.
     * @param oraber A fix óradíj.
     * @return A kedvezmény levonása utáni nettó fizetendő végösszeg (double).
     */
    public abstract double kedvezmenySzamit(int alkatreszkoltseg, int ora, int oraber);
    
    /**
     * Lekéri a csomag nevét.
     * @return A csomag neve String formátumban.
     */
    public String getNev() {
        return nev;
    }
}