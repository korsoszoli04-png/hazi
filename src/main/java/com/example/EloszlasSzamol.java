package com.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class EloszlasSzamol {

/**
 * Kiszámítja a különböző kategóriák százalékos arányát.
 * * Ez a metódus a darabszámokból és az összes darabszámból (totalCount) hoz létre
 * egy olyan Map-et, amelyben a kulcsokhoz a kerekített százalékos arányok tartoznak.
 * * @param counts Egy Map, amely a kategóriákat (String) és az azokhoz tartozó darabszámokat (Long) tartalmazza.
 * @param totalCount Az összes elem száma (a teljes populáció mérete).
 * @return Map<String, Double>, amely az egyes kategóriák százalékos eloszlását tárolja.
 */
    private static Map<String, Double> calculatePercentage(Map<String, Long> counts, int totalCount) {
        if (totalCount == 0) {
            return new HashMap<>();
        }
        
        Map<String, Double> percentageMap = new HashMap<>();
        for (Map.Entry<String, Long> entry : counts.entrySet()) {
            double percentage = (double) entry.getValue() * 100.0 / totalCount;
            percentageMap.put(entry.getKey(), Math.round(percentage * 100.0) / 100.0);
        }
        return percentageMap;
    }


    /**
     * Kiszámítja az autók márkájának százalékos eloszlását.
     * @param tarolo Az UgyfelTarolo, amely az adatokat tartalmazza.
     * @return Map<Márkanév, Százalékos eloszlás>
     */
public static Map<String, Double> getMarkakEloszlasa(UgyfelTarolo tarolo) {
        List<Ugyfel> ugyfelek = tarolo.getOsszesUgyfel();
        int osszesUgyfel = ugyfelek.size();

        if (osszesUgyfel == 0) {
            return new HashMap<>();
        }

        Map<String, Long> markaSzamok = new HashMap<>();

        for (Ugyfel u : ugyfelek) {
            String markanev = u.getMarka();
            Long jelenlegiSzam = markaSzamok.get(markanev);
            
            if (jelenlegiSzam == null) {
                markaSzamok.put(markanev, 1L);
            } else {
                markaSzamok.put(markanev, jelenlegiSzam + 1);
            }
        }

        return calculatePercentage(markaSzamok, osszesUgyfel);
    }

    /**
     * Kiszámítja a szervizcsomagok százalékos eloszlását.
     * @param tarolo Az UgyfelTarolo, amely az adatokat tartalmazza.
     * @return Map<Csomag Név, Százalékos eloszlás>
     */
public static Map<String, Double> getCsomagokEloszlasa(UgyfelTarolo tarolo) {
        List<Ugyfel> ugyfelek = tarolo.getOsszesUgyfel();
        int osszesUgyfel = ugyfelek.size();

        if (osszesUgyfel == 0) {
            return new HashMap<>();
        }

        Map<String, Long> csomagSzamok = new HashMap<>();

        for (Ugyfel u : ugyfelek) {
            String csomagnev = u.getCsomag().getNev();
            Long jelenlegiSzam = csomagSzamok.get(csomagnev);
            
            if (jelenlegiSzam == null) {
                csomagSzamok.put(csomagnev, 1L);
            } else {
                csomagSzamok.put(csomagnev, jelenlegiSzam + 1);
            }
        }
        
        return calculatePercentage(csomagSzamok, osszesUgyfel);
    }


    /**
     * Kiszámítja a Munkadíj és az Alkatrészköltség százalékos eloszlását az összes szervizbejegyzés alapján.
     * * @param szervizTarolo A SzervizTarolo, amely a bejegyzéseket tartalmazza.
     * @param oraber A fix órabér.
     * @return Map<Kategória, Százalékos eloszlás>
     */
    public static Map<String, Double> getPenzEloszlasa(SzervizTarolo szervizTarolo, int oraber) {
        
        List<Szerviz> osszesSzerviz = szervizTarolo.getOsszesSzervizBejegyzes();
        
        double teljesAlkatreszKoltseg = 0.0;
        double teljesMunkadijKoltseg = 0.0;
        
        for (Szerviz szerviz : osszesSzerviz) {
            teljesAlkatreszKoltseg += szerviz.getAlkatreszkoltseg();
            teljesMunkadijKoltseg += (double)szerviz.getJavitasraSzantOra() * oraber;
        }
        
        double teljesOsszeg = teljesAlkatreszKoltseg + teljesMunkadijKoltseg;

        if (teljesOsszeg == 0) {
            return new HashMap<>();
        }

        Map<String, Double> penzEloszlas = new HashMap<>();
        
        double alkatreszSzazalek = Math.round(teljesAlkatreszKoltseg * 100.0 / teljesOsszeg * 100.0) / 100.0;
        double munkadijSzazalek = Math.round(teljesMunkadijKoltseg * 100.0 / teljesOsszeg * 100.0) / 100.0;
        
        penzEloszlas.put("Alkatrész Költség", alkatreszSzazalek);
        penzEloszlas.put("Munkadíj Költség", munkadijSzazalek);
        
        return penzEloszlas;
    }
}