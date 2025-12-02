package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll; 
import static org.junit.jupiter.api.Assertions.*;// Ez adja az assertEquals, assertTrue stb. metódusokat

/**
 * Teszteli az Alap, Komfort és Prémium csomagok kedvezményszámítási logikáját.
 */
public class CsomagKedvezmenyTest {

    // A tesztekhez használt fix órabér
    private static final int ORABER = 10000;
    
    // A statikus Csomag objektumok
    private static Alap alapCsomag;
    private static Komfort komfortCsomag;
    private static Premium premiumCsomag;

    // JUnit 5: @BeforeAll metódusnak public és static-nak kell lennie
    @BeforeAll
    public static void setUp() {
        // A statikus blokk biztosítja, hogy a Csomag osztály inicializálva legyen.
        alapCsomag = Csomag.ALAP;
        komfortCsomag = Csomag.KOMFORT;
        premiumCsomag = Csomag.PREMIUM;
        
        // Ellenőrizzük, hogy a statikus értékek is helyesek legyenek (0.05, 0.50, 0.15)
        // Megjegyzés: Feltételezve, hogy az Alap csomagban a getter neve getAlkatreszKedvSzorzo()
        assertEquals(0.50, komfortCsomag.getMunkadijSzorzo(), 0.001);
        assertEquals(0.05, ((Alap)alapCsomag).getAlapkedv(), 0.001);
         assertEquals(0.15, premiumCsomag.getVegosszegKedv(), 0.001);
        
    }

    // -------------------------------------------------------------------------
    // 1. ALAP CSOMAG TESZT
    // -------------------------------------------------------------------------
    
    @Test
    public void testAlapCsomagKedvezmeny() {
        // Elvárt végösszeg: 120.000 - 5.000 = 115.000 Ft
        double elvartVegosszeg = 115000.0;
        
        double tenylegesVegosszeg = alapCsomag.kedvezmenySzamit(100000, 2, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    // -------------------------------------------------------------------------
    // 2. KOMFORT CSOMAG TESZT
    // -------------------------------------------------------------------------
    
    @Test
    public void testKomfortCsomagKedvezmeny_A_TullepteIdo() {
        // (20.000 alkatrész + 20.000 munkadíj) - 10.000 kedv. = 30.000 Ft
        double elvartVegosszeg = 30000.0;
        double tenylegesVegosszeg = komfortCsomag.kedvezmenySzamit(20000, 2, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    @Test
    public void testKomfortCsomagKedvezmeny_B_AlattaIdo() {
        // (50.000 alkatrész + 10.000 munkadíj) - 0 kedv. = 60.000 Ft
        double elvartVegosszeg = 60000.0;
        double tenylegesVegosszeg = komfortCsomag.kedvezmenySzamit(50000, 1, ORABER); 
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    // -------------------------------------------------------------------------
    // 3. PRÉMIUM CSOMAG TESZT
    // -------------------------------------------------------------------------
    
    @Test
    public void testPremiumCsomagKedvezmeny() {
        // Elvárt végösszeg: 76.500 Ft
        double elvartVegosszeg = 76500.0;
        double tenylegesVegosszeg = premiumCsomag.kedvezmenySzamit(50000, 4, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
}