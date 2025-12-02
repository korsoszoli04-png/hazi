package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

/**
 * Teszteli az EloszlasSzamol osztály statikus eloszlás-számító metódusait.
 */
public class EloszlasSzamolTest {

    private UgyfelTarolo ugyfelTarolo;
    private SzervizTarolo szervizTarolo;
    private static final int ORABER = 10000;
    
    @BeforeEach
    void Elokeszit() {
        ugyfelTarolo = new UgyfelTarolo();
        szervizTarolo = new SzervizTarolo();
        Csomag alap = Csomag.ALAP;
        Csomag komfort = Csomag.KOMFORT;
        
        ugyfelTarolo.ugyfelHozzaadasa(new Ugyfel("U1", "Cím", "M-FORD", alap, "Ford"));
        ugyfelTarolo.ugyfelHozzaadasa(new Ugyfel("U2", "Cím", "M-OPEL", alap, "Opel"));
        ugyfelTarolo.ugyfelHozzaadasa(new Ugyfel("U3", "Cím", "C-TOYOTA", komfort, "Toyota"));
        ugyfelTarolo.ugyfelHozzaadasa(new Ugyfel("U4", "Cím", "C-MAZDA", komfort, "Mazda"));

        szervizTarolo.bejegyzesHozzaadasa(new Szerviz("M-FORD", 10000, 1));
        szervizTarolo.bejegyzesHozzaadasa(new Szerviz("M-OPEL", 50000, 4)); 
    }

    @Test
    public void testGetMarkakEloszlasa() {
        Map<String, Double> results = EloszlasSzamol.getMarkakEloszlasa(ugyfelTarolo);
        
        assertEquals(4, results.size());
        assertEquals(25.0, results.get("Ford"), 0.01);
        assertEquals(25.0, results.get("Opel"), 0.01);
    }
    
    @Test
    public void testGetCsomagokEloszlasa() {
        Map<String, Double> results = EloszlasSzamol.getCsomagokEloszlasa(ugyfelTarolo);
        
        assertEquals(2, results.size());
        
        assertEquals(50.0, results.get("Alap"), 0.01, "Az Alap csomagnak 50%-nak kell lennie.");
        assertEquals(50.0, results.get("Komfort"), 0.01, "A Komfort csomagnak 50%-nak kell lennie.");
    }


    @Test
    public void testGetPenzEloszlasa() {
        Map<String, Double> results = EloszlasSzamol.getPenzEloszlasa(szervizTarolo, ORABER);

        assertEquals(54.55, results.get("Alkatrész Költség"), 0.01, "Az alkatrész eloszlásának hibás.");
        assertEquals(45.45, results.get("Munkadíj Költség"), 0.01, "A munkadíj eloszlásának hibás.");
    }
}