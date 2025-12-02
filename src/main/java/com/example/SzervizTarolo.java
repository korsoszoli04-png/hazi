package com.example;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class SzervizTarolo {
    private final Map<String, List<Szerviz>> szervizNaplo;

    /**
     * Konstruktor: Inicializálja a belső szerviznaplót egy új HashMap-pel.
     */
    public SzervizTarolo() {
        this.szervizNaplo = new HashMap<>();
    }
    
    /**
     * Szerviz bejegyzés hozzáadása a megfelelő jármű rendszámához.
     * Ha a rendszám még nem létezik, új listát hoz létre számára.
     * @param ujBejegyzes A hozzáadandó Szerviz objektum.
     */
public void bejegyzesHozzaadasa(Szerviz ujBejegyzes) {
    String rendszam = ujBejegyzes.getRendszam();
    
    List<Szerviz> jarmuBejegyzesek;

    if (szervizNaplo.containsKey(rendszam)) {
        jarmuBejegyzesek = szervizNaplo.get(rendszam);
    } else {
        jarmuBejegyzesek = new ArrayList<>();
        szervizNaplo.put(rendszam, jarmuBejegyzesek);
    }
    jarmuBejegyzesek.add(ujBejegyzes);
}
    
    /**
     * Szerviz bejegyzések lekérdezése rendszám alapján.
     * @param rendszam A keresett jármű rendszáma.
     * @return Az adott járműhöz tartozó Szerviz bejegyzések listája, 
     * vagy egy üres lista, ha a rendszám nem található.
     */
    public List<Szerviz> getBejegyzesekRendszamAlapjan(String rendszam) {
        return szervizNaplo.getOrDefault(rendszam, new ArrayList<>());
    }
    
    /**
     * Egy jármű összes szervizbejegyzésének törlése rendszám alapján.
     * @param rendszam A jármű rendszáma.
     * @return true, ha a törlés sikeres (létezett a rendszám).
     */
    public boolean bejegyzesekTorlese(String rendszam) {
        return szervizNaplo.remove(rendszam) != null;
    }

    /**
     * Kiszámítja az összes járműre eső kedvezményes végösszeget az összes bejegyzés alapján.
     * @param ugyfelTarolo A központi tároló az ügyfél/csomag adatok lekéréséhez.
     * @param oraber A szervizóra fix ára (Ft/óra).
     * @return Map<Rendszám, Fizetendő Végösszeg (Double)>
     */
    public Map<String, Double> getOsszesFizetendoKoltseg(UgyfelTarolo ugyfelTarolo, int oraber) {
        
        Map<String, Double> fizetendoKoltsegek = new HashMap<>();
        for (String rendszam : szervizNaplo.keySet()) {
            
            List<Szerviz> bejegyzesek = szervizNaplo.get(rendszam);
            Ugyfel ugyfel = ugyfelTarolo.ugyfelKereseseRendszamAlapjan(rendszam);
            if (ugyfel == null || bejegyzesek.isEmpty()) {
                continue; 
            }
            
            Csomag csomag = ugyfel.getCsomag();
            double osszesFizetendo = 0.0;
            
            for (Szerviz szerviz : bejegyzesek) {
                int alkatreszKoltseg = szerviz.getAlkatreszkoltseg();
                int ora = szerviz.getJavitasraSzantOra();
                
                double fizetendoErreABejegyzesre = csomag.kedvezmenySzamit(alkatreszKoltseg, ora, oraber);
                osszesFizetendo += fizetendoErreABejegyzesre;
            }
            fizetendoKoltsegek.put(rendszam, osszesFizetendo);
        }
        
        return fizetendoKoltsegek;
    }

    /**
     * Visszaadja az összes szervizbejegyzés listáját (az összes járműre vonatkozóan).
     * @return Az összes Szerviz bejegyzés egyetlen List<Szerviz> formában.
     */
    public List<Szerviz> getOsszesSzervizBejegyzes() {
        List<Szerviz> osszes = new ArrayList<>();
        for (List<Szerviz> bejegyzesek : szervizNaplo.values()) {
            osszes.addAll(bejegyzesek);
        }
        return osszes;
    }

    /**
     * JSON fájlból beolvassa a szerviz adatokat az alapértelmezett fájlnévvel ("szerviz.json").
     */
    public void adatokBetolteseJsonbol() {
        this.szervizNaplo.clear();

        try (Reader reader = Files.newBufferedReader(Paths.get("szerviz.json"))) {
            Gson gson = new Gson();
            java.lang.reflect.Type szervizMapTipus = new TypeToken<Map<String, List<Szerviz>>>() {}.getType();
        
            Map<String, List<Szerviz>> betoltottMap = gson.fromJson(reader, szervizMapTipus);
            
            if (betoltottMap != null) {
                this.szervizNaplo.putAll(betoltottMap); 
            }

        } catch (IOException e) {
            System.err.println("JSON fájl (" + "szerviz.json" + ") nem található vagy olvasási hiba történt. Üres tárolóval indul.");
        }

    }

    /**
     * A tároló aktuális tartalmát JSON fájlba írja ("szerviz.json").
     */
    public void adatokMenteseJsonba() {
        try (Writer writer = Files.newBufferedWriter(Paths.get("szerviz.json"))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(this.szervizNaplo, writer);
        } catch (IOException e) {
            System.err.println("A szerviz adatok mentése a fájlba (" + "szerviz.json" + ") sikertelen!");
        }
    }
}