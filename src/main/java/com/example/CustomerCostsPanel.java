package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * CustomerCostsPanel: Ügyfelek teljes költségének listázására szolgáló panel.
 * Tartalmaz egy görgethető JTable-t és egy "Vissza" gombot.
 */
public class CustomerCostsPanel extends JPanel {

    private final JTable costsTable;
    private final JButton backButton;
    private final JScrollPane scrollPane;
    
    // Ideális esetben a Tarolo osztályoktól kapná meg az adatokat
    private final UgyfelTarolo ugyfelTarolo;
    private final SzervizTarolo szervizTarolo;

    // A konstruktorban megkapjuk a "Vissza" gomb akcióját és a Tarolo osztályokat
    public CustomerCostsPanel(ActionListener backAction, UgyfelTarolo ugyfelTarolo, SzervizTarolo szervizTarolo) {
        this.backButton = new JButton("Vissza");
        this.costsTable = new JTable();
        this.scrollPane = new JScrollPane(costsTable);
        this.ugyfelTarolo = ugyfelTarolo;
        this.szervizTarolo = szervizTarolo;
        
        initComponents(backAction);
    }

    private void initComponents(ActionListener backAction) {
        
        // --- Akciók ---
        backButton.addActionListener(backAction);
        
        // --- Adatmodell feltöltése ---
        // A táblázat a megjelenítés előtt feltölti az adatokat
        DefaultTableModel model = createTableModel();
        costsTable.setModel(model);
        costsTable.setRowHeight(25);
        
        // --- ELRENDEZÉS (BorderLayout a görgethető táblázathoz) ---
        this.setLayout(new BorderLayout(10, 10)); // Térköz 10 pixel
        
        // Gombpanel létrehozása az alsó részhez (jobbra igazítva)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(backButton);
        
        // 1. Táblázat elhelyezése a CENTER-be (ez teszi görgethetővé és teljes szélességűvé)
        this.add(scrollPane, BorderLayout.CENTER);
        
        // 2. Gomb elhelyezése alulra (SOUTH)
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Létrehozza a DefaultTableModel-t az összes ügyfél teljes költségének kiszámításával.
     */
    private DefaultTableModel createTableModel() {
        String[] columnNames = {"Ügyfél neve", "Rendszám", "Márka", "Szervizcsomag", "Összes Költség (Ft)"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Lekérjük az összes ügyfelet a listából (Gyűjtemény Keretrendszer alkalmazása)
        List<Ugyfel> ugyfelek = ugyfelTarolo.getOsszesUgyfel();
        
        for (Ugyfel ugyfel : ugyfelek) {
            String rendszam = ugyfel.getRendszam();
            
            // Lekérjük az összes szervizbejegyzést az adott rendszámhoz
            List<Szerviz> szervizBejegyzesek = szervizTarolo.getBejegyzesekRendszamAlapjan(rendszam);
            
            double osszesKoltseg = 0.0;
            double oraBer = 10000.0; // Feltételezett órabér a számításhoz
            
double osszesFizetendoNetto = 0.0; // <-- Nettó összeg tárolására
        Csomag csomag = ugyfel.getCsomag();
        
        // Kiszámítjuk a TELJES FIZETENDŐ ÖSSZEGET a kedvezmények UTÁN
        for (Szerviz szerviz : szervizBejegyzesek) {
            int alkatreszKoltseg = szerviz.getAlkatreszkoltseg();
            int ora = szerviz.getJavitasraSzantOra();
            
            // Meghívjuk a Csomag kedvezménySzamit metódusát, ami a NETTÓ VÉGÖSSZEGET adja vissza
            double fizetendoErreABejegyzesre = csomag.kedvezmenySzamit(
                alkatreszKoltseg, 
                ora, 
                (int) (oraBer) // Az órabért használjuk
            );
            
            osszesFizetendoNetto += fizetendoErreABejegyzesre; // Összeadjuk a nettó végösszegeket
        }
            
            // Új sor hozzáadása a modellhez
            model.addRow(new Object[]{
                ugyfel.getNev(),
                rendszam,
                ugyfel.getMarka(),
                ugyfel.getCsomag().getNev(),
                // Formázás: 
                String.format("%,.0f Ft", osszesFizetendoNetto)
            });
        }
        
        return model;
    }
    
    /**
     * Nyilvános metódus a táblázat adatainak manuális frissítésére (pl. kártyaváltáskor).
     */
    public void refreshData() {
        costsTable.setModel(createTableModel());
    }
}