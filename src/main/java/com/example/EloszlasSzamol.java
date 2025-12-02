package com.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * EloszlasSzamito osztály: Számítja a különböző kategóriák százalékos eloszlását
 * az UgyfelTarolo adatai alapján.
 */
public class EloszlasSzamol {

    // --- Segédmetódus a százalékos eloszlás kiszámításához ---
    private static Map<String, Double> calculatePercentage(Map<String, Long> counts, int totalCount) {
        if (totalCount == 0) {
            return new HashMap<>();
        }
        
        Map<String, Double> percentageMap = new HashMap<>();
        for (Map.Entry<String, Long> entry : counts.entrySet()) {
            double percentage = (double) entry.getValue() * 100.0 / totalCount;
            // Kerekítés két tizedesjegyre
            percentageMap.put(entry.getKey(), Math.round(percentage * 100.0) / 100.0);
        }
        return percentageMap;
    }

    // -------------------------------------------------------------------------
    // 1. MÁRKÁK ELOSZLÁSA
    // -------------------------------------------------------------------------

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

        // Csoportosítás márkák szerint és megszámolás (Java Stream API használatával)
        Map<String, Long> markaSzamok = ugyfelek.stream()
            .collect(Collectors.groupingBy(Ugyfel::getMarka, Collectors.counting()));

        // Százalékos arány kiszámítása
        return calculatePercentage(markaSzamok, osszesUgyfel);
    }

    // -------------------------------------------------------------------------
    // 2. CSOMAGOK ELOSZLÁSA
    // -------------------------------------------------------------------------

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

        // Csoportosítás csomag neve szerint és megszámolás
        Map<String, Long> csomagSzamok = ugyfelek.stream()
            .collect(Collectors.groupingBy(u -> u.getCsomag().getNev(), Collectors.counting()));

        // Százalékos arány kiszámítása
        return calculatePercentage(csomagSzamok, osszesUgyfel);
    }

    // -------------------------------------------------------------------------
    // 3. PÉNZ ELOSZLÁSA (Munkadíj vs. Alkatrész teljes aránya)
    // -------------------------------------------------------------------------

    /**
     * Kiszámítja a Munkadíj és az Alkatrészköltség százalékos eloszlását az összes szervizbejegyzés alapján.
     * FIGYELEM: Ehhez a függvénynek szüksége van a SzervizTarolo-ra is!
     * Ezt a függvényt a CarServiceGUI-ban kell megfelelően kezelni.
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
        
        // Százalékos számítás
        double alkatreszSzazalek = Math.round(teljesAlkatreszKoltseg * 100.0 / teljesOsszeg * 100.0) / 100.0;
        double munkadijSzazalek = Math.round(teljesMunkadijKoltseg * 100.0 / teljesOsszeg * 100.0) / 100.0;
        
        penzEloszlas.put("Alkatrész Költség", alkatreszSzazalek);
        penzEloszlas.put("Munkadíj Költség", munkadijSzazalek);
        
        return penzEloszlas;
    }
}