
package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarServiceGUITest {

    private UgyfelTarolo ugyfelTarolo;
    private SzervizTarolo szervizTarolo;
    private static final String Test1 = "TES-001";
    private static final String Test2 = "TES-002";

    @BeforeEach
    void setUp() {
        ugyfelTarolo = new UgyfelTarolo();
        szervizTarolo = new SzervizTarolo();
        
        Csomag alap = Csomag.ALAP;
        
        Ugyfel u1 = new Ugyfel("Teszt Béla", "Cím 1", Test1, alap, "Audi");
        Ugyfel u2 = new Ugyfel("Teszt Anna", "Cím 2", Test2, alap, "BMW");
        
        ugyfelTarolo.ugyfelHozzaadasa(u1);
        ugyfelTarolo.ugyfelHozzaadasa(u2);
        
        Szerviz s1 = new Szerviz(Test1, 10000, 1);
        szervizTarolo.bejegyzesHozzaadasa(s1);
    }

    @Test
    public void testConfirmSaveAction() {
        double ujSzazalek = 0.15; 

        Csomag.PREMIUM.setVegosszegKedv(ujSzazalek);
        
        double aktualisSzorzo = ((Premium)Csomag.PREMIUM).getVegosszegKedv();
        
        assertEquals(ujSzazalek, aktualisSzorzo, 0.001);
    }

    @Test
    public void testConfirmSearchActionFail() {
        Ugyfel talalt = ugyfelTarolo.ugyfelKereseseRendszamAlapjan("fdsfes");
        
        assertNull(talalt);
    }
    
    @Test
    public void testConfirmSearchActionSuccess() {

        Ugyfel talalt = ugyfelTarolo.ugyfelKereseseRendszamAlapjan(Test2);
        

        assertNotNull(talalt);
        assertEquals("BMW", talalt.getMarka());
    }

    @Test
    public void testConfirmDeleteActionSuccess() {    
        assertNotNull(ugyfelTarolo.ugyfelKereseseRendszamAlapjan(Test1));
        ugyfelTarolo.ugyfelTorlese(Test1);
        szervizTarolo.bejegyzesekTorlese(Test1);        
        assertNull(ugyfelTarolo.ugyfelKereseseRendszamAlapjan(Test1));
        assertTrue(szervizTarolo.getBejegyzesekRendszamAlapjan(Test1).isEmpty());
    }




}
