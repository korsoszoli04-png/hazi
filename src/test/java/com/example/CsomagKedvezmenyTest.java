package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll; 
import static org.junit.jupiter.api.Assertions.*;


public class CsomagKedvezmenyTest {

 
    private static final int ORABER = 10000;
    

    private static Alap alapCsomag;
    private static Komfort komfortCsomag;
    private static Premium premiumCsomag;


    @BeforeAll
    public static void setUp() {
        alapCsomag = Csomag.ALAP;
        komfortCsomag = Csomag.KOMFORT;
        premiumCsomag = Csomag.PREMIUM;
        
        assertEquals(0.50, komfortCsomag.getMunkadijSzorzo(), 0.001);
        assertEquals(0.05, ((Alap)alapCsomag).getAlapkedv(), 0.001);
         assertEquals(0.15, premiumCsomag.getVegosszegKedv(), 0.001);
        
    }

    
    @Test
    public void testAlapCsomagKedvezmeny() {
        double elvartVegosszeg = 115000.0;
        
        double tenylegesVegosszeg = alapCsomag.kedvezmenySzamit(100000, 2, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    
    @Test
    public void testKomfortCsomagKedvezmeny_A_TullepteIdo() {

        double elvartVegosszeg = 30000.0;
        double tenylegesVegosszeg = komfortCsomag.kedvezmenySzamit(20000, 2, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    @Test
    public void testKomfortCsomagKedvezmeny_B_AlattaIdo() {

        double elvartVegosszeg = 60000.0;
        double tenylegesVegosszeg = komfortCsomag.kedvezmenySzamit(50000, 1, ORABER); 
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
    
    
    @Test
    public void testPremiumCsomagKedvezmeny() {
        double elvartVegosszeg = 76500.0;
        double tenylegesVegosszeg = premiumCsomag.kedvezmenySzamit(50000, 4, ORABER);
        
        assertEquals(elvartVegosszeg, tenylegesVegosszeg, 0.01);
    }
}