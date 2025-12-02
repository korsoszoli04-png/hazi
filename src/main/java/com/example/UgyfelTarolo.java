package com.example;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class UgyfelTarolo {

    private List<Ugyfel> ugyfelekListaja;

    /**
     * Konstruktor: Inicializálja az ügyféllistát egy új ArrayList-tel.
     */
    public UgyfelTarolo() {
        this.ugyfelekListaja = new ArrayList<>();
    }
    
    /**
     * Hozzáad egy új ügyfél objektumot a tárolóhoz, ha a rendszám nem létezik.
     */
    public boolean ugyfelHozzaadasa(Ugyfel ujUgyfel) {
        String rendszam = ujUgyfel.getRendszam();
        
        if (ugyfelKereseseRendszamAlapjan(rendszam) != null) {
            return false;
        }
        
        ugyfelekListaja.add(ujUgyfel);
        return true;
    }
    
    /**
     * Keresi és visszaadja az ügyfél objektumot a rendszáma alapján.
     */
    public Ugyfel ugyfelKereseseRendszamAlapjan(String rendszam) {
        for (Ugyfel u : ugyfelekListaja) {
            // Megjegyzés: Itt a kis- és nagybetű érzékeny "equals" metódus van használva.
            if (u.getRendszam().equals(rendszam)) {
                return u;
            }
        }
        return null;
    }
    
    /**
     * Törli az ügyfél objektumot a tárolóból a rendszáma alapján.
     */
    public boolean ugyfelTorlese(String rendszam) {
        Ugyfel torlendoUgyfel = ugyfelKereseseRendszamAlapjan(rendszam);
        
        if (torlendoUgyfel != null) {
            return ugyfelekListaja.remove(torlendoUgyfel);
        }
        return false;
    }

    /**
     * Visszaadja az összes tárolt ügyfél listájának másolatát.
     */
    public List<Ugyfel> getOsszesUgyfel() {
        return new ArrayList<>(ugyfelekListaja); 
    }
    
    /**
     * Visszaadja a tárolóban lévő ügyfelek számát.
     */
    public int getUgyfelekSzama() {
        return ugyfelekListaja.size();
    }

    /**
     * A tároló aktuális tartalmát pontosvesszővel elválasztva TXT fájlba menti.
     */
    public void adatokMenteseTxtbe() {
    try (BufferedWriter writer = Files.newBufferedWriter(Paths.get("ugyfelek.txt"))) {
        
        for (Ugyfel u : ugyfelekListaja) {
            String line = u.getNev() + "," + 
                          u.getCim() + "," +
                          u.getRendszam() + "," +
                          u.getMarka() + "," +
                          u.getCsomag().getNev()+"\n";
            
            writer.write(line);
            writer.newLine();
        }

    } catch (IOException e) {
        System.err.println("Az adatok mentése a TXT fájlba sikertelen!");
    }
}

/**
 * A beolvasott csomagnév String alapján visszaadja a megfelelő statikus Csomag objektumot.
 */
private Csomag getCsomagObjektumNevAlapjan(String csomagnev) {
    switch (csomagnev) {
        case "ALAP":
            return Csomag.ALAP;
        case "KOMFORT":
            return Csomag.KOMFORT;
        case "PRÉMIUM":
            return Csomag.PREMIUM;
        default:
            System.err.println("Ismeretlen csomagot találtunk: " + csomagnev);
            return Csomag.ALAP; 
    }
}

/**
 * Szöveges fájlból beolvassa az ügyfelek adatait és feltölti a tárolót.
 */
public void adatokBetolteseTxtbol() {
    this.ugyfelekListaja.clear(); 

    try {
        List<String> lines = Files.readAllLines(Paths.get("ugyfelek.txt"));

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(",");

            if (parts.length != 5) {
                System.err.println("Hibás adatformátum a sorban: " + line);
                continue;
            }

            String nev = parts[0];
            String cim = parts[1];
            String rendszam = parts[2];
            String marka = parts[3];
            String csomagnev = parts[4];
            
            Csomag csomagObjektum = getCsomagObjektumNevAlapjan(csomagnev.toUpperCase());

            Ugyfel ujUgyfel = new Ugyfel(nev, cim, rendszam, csomagObjektum, marka);
            ugyfelHozzaadasa(ujUgyfel);
        }

    } catch (IOException e) {
        System.err.println("TXT fájl (" + "ugyfelek.txt" + ") nem található.");
    }
}
}