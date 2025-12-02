package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.*;
import java.util.List;

public class CustomerCostsPanel extends JPanel {

    private final JTable costsTable;
    private final JButton backButton;
    private final JScrollPane scrollPane;
    
    private final UgyfelTarolo ugyfelTarolo;
    private final SzervizTarolo szervizTarolo;

    /**
     * Konstruktor: Inicializálja a Költséglista Panelt.
     * @param backAction A Vissza gombhoz rendelt akció.
     * @param ugyfelTarolo Az ügyfelek tárolója.
     * @param szervizTarolo A szervizbejegyzések tárolója.
     */
    public CustomerCostsPanel(ActionListener backAction, UgyfelTarolo ugyfelTarolo, SzervizTarolo szervizTarolo) {
        this.backButton = new JButton("Vissza");
        this.costsTable = new JTable();
        this.scrollPane = new JScrollPane(costsTable);
        this.ugyfelTarolo = ugyfelTarolo;
        this.szervizTarolo = szervizTarolo;
        
        initComponents(backAction);
    }

    /**
     * Inicializálja a Swing komponenseket és beállítja az elrendezést (BorderLayout).
     * @param backAction A Vissza gombhoz rendelt akció.
     */
    private void initComponents(ActionListener backAction) {
        
        backButton.addActionListener(backAction);
        
        DefaultTableModel model = createTableModel();
        costsTable.setModel(model);
        costsTable.setRowHeight(25);

        this.setLayout(new BorderLayout(10, 10));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(backButton);
        
        this.add(scrollPane, BorderLayout.CENTER);
        
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Létrehozza a táblázatmodellt az összes ügyfél kedvezményes költségével.
     * * Végigmegy az összes ügyfélen, kiszámítja a nettó költséget a csomagok alapján.
     * @return Az elkészített DefaultTableModel (feltöltve).
     */
    private DefaultTableModel createTableModel() {
        String[] columnNames = {"Ügyfél neve", "Rendszám", "Márka", "Szervizcsomag", "Összes Költség (Ft)"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };


        List<Ugyfel> ugyfelek = ugyfelTarolo.getOsszesUgyfel();
        
        for (Ugyfel ugyfel : ugyfelek) {
            String rendszam = ugyfel.getRendszam();
            
            List<Szerviz> szervizBejegyzesek = szervizTarolo.getBejegyzesekRendszamAlapjan(rendszam);
            
            double oraBer = 10000.0;
            
double osszesFizetendoNetto = 0.0;
        Csomag csomag = ugyfel.getCsomag();
        
        for (Szerviz szerviz : szervizBejegyzesek) {
            int alkatreszKoltseg = szerviz.getAlkatreszkoltseg();
            int ora = szerviz.getJavitasraSzantOra();
            
            double fizetendoErreABejegyzesre = csomag.kedvezmenySzamit(
                alkatreszKoltseg, 
                ora, 
                (int) (oraBer)
            );
            
            osszesFizetendoNetto += fizetendoErreABejegyzesre;
        }
            
            model.addRow(new Object[]{
                ugyfel.getNev(),
                rendszam,
                ugyfel.getMarka(),
                ugyfel.getCsomag().getNev(), 
                String.format("%,.0f Ft", osszesFizetendoNetto)
            });
        }
        
        return model;
    }
    
    /**
     * Frissíti a táblázat adatait (újraolvassa a Tarolo-ból).
     * Szükséges a mentési akciók utáni adatfrissítéshez.
     */
    public void refreshData() {
        costsTable.setModel(createTableModel());
    }
}