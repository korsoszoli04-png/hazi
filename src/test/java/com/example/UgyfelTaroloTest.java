package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UgyfelTaroloTest {

    @Test
    public void shouldFindUgyfelByRendszam() {
        UgyfelTarolo tarolo = new UgyfelTarolo();
        Csomag alap = Csomag.ALAP;
        Ugyfel u = new Ugyfel("Teszt", "Cím", "FIND-ME", alap, "BMW");
        tarolo.ugyfelHozzaadasa(u);
        
        Ugyfel found = tarolo.ugyfelKereseseRendszamAlapjan("FIND-ME");
        assertEquals("BMW", found.getMarka()); 
    }

    @Test
    public void shouldDeleteUgyfel(){
        UgyfelTarolo tarolo = new UgyfelTarolo();
        Csomag alap = Csomag.ALAP;
        Ugyfel u = new Ugyfel("Teszt", "Cím", "ABC-123", alap, "BMW");
        tarolo.ugyfelHozzaadasa(u);
        tarolo.ugyfelTorlese("ABC-123");
        assertEquals(null,tarolo.ugyfelKereseseRendszamAlapjan("ABC-123"));
    }

    @Test
    public void shouldGetSize(){
        UgyfelTarolo tarolo = new UgyfelTarolo();
        Csomag alap = Csomag.ALAP;
        Ugyfel u = new Ugyfel("Teszt", "Cím", "ABC-123", alap, "BMW");
        tarolo.ugyfelHozzaadasa(u);
        assertEquals(1,tarolo.getUgyfelekSzama());
    }
}
    
