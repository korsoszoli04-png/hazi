package com.example;

import javax.swing.table.DefaultTableModel;

public class UgyfelModelSeged {
    /**
     * Létrehozza az alapértelmezett, üres táblázatmodellt az ügyfél keresési eredményeihez.
     * Ez szolgálja a fejléceket.
     */
    public static DefaultTableModel createEmptyTableModel() {
        String[] columnNames = {"Ügyfél neve", "Cím", "Rendszám", "Márka", "Csomag"};
        return new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { 
                return false; 
            } 
        };
    }

    /**
     * Létrehozza a táblázatmodellt egyetlen ügyfél adataival (keresési találat).
     */
    public static DefaultTableModel createSearchResultModel(Ugyfel ugyfel) {
        DefaultTableModel model = createEmptyTableModel(); 

        model.addRow(new Object[]{
            ugyfel.getNev(),
            ugyfel.getCim(),
            ugyfel.getRendszam(),
            ugyfel.getMarka(),
            ugyfel.getCsomag().getNev()
        });
        
        return model;
    }
}