package com.example;

public class Szerviz {

    private String rendszam;
    private int alkatreszkoltseg;
    private int javitasraSzantOra;
    /**
     * Konstruktor a Szerviz bejegyzés létrehozására.
     * @param rendszam A jármű rendszáma, amelyen a beavatkozás történt.
     * @param alkatreszkoltseg Az alkatrészek Ft-ban kifejezett költsége.
     * @param javitasraSzantOra A javításra fordított idő órában.
     */
    public Szerviz(String rendszam, int alkatreszkoltseg, int javitasraSzantOra) {
        this.rendszam = rendszam;
        this.alkatreszkoltseg = alkatreszkoltseg;
        this.javitasraSzantOra = javitasraSzantOra;
    }

    /**
     * Lekéri a jármű rendszámát.
     * @return A rendszám String formátumban.
     */
    public String getRendszam() {
        return rendszam;
    }

    /**
     * Lekéri az alkatrészek Ft-ban kifejezett költségét.
     * @return Az alkatrészköltség.
     */
    public int getAlkatreszkoltseg() {
        return alkatreszkoltseg;
    }
    /**
     * Lekéri a javításra fordított időt.
     * @return Az eltöltött idő egész számban (órában).
     */
    public int getJavitasraSzantOra() {
        return javitasraSzantOra;
    }
}