package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Color;

public class ServicePackageInfoPanel extends JPanel {

    private final JTable servicePackagesTable;
    private final JButton backButton; 

    /**
     * Konstruktor: Inicializálja a panelt.
     * @param backAction A Vissza gombhoz rendelt akció (navigálás a főmenüre).
     */
    public ServicePackageInfoPanel(ActionListener backAction) {
        this.servicePackagesTable = new JTable();
        this.backButton = new JButton("Vissza");

        initComponents(backAction);
    }

    /**
     * Inicializálja a komponenseket és beállítja az elrendezést (BorderLayout).
     * @param backAction A Vissza gombhoz rendelt akció.
     */
    private void initComponents(ActionListener backAction) {
        backButton.addActionListener(backAction);
        servicePackagesTable.setModel(createTableModel());
        servicePackagesTable.setRowHeight(125); 
        servicePackagesTable.setBackground(Color.WHITE);
        
        JTableHeader tableHeader = servicePackagesTable.getTableHeader();
        tableHeader.setBackground(Color.LIGHT_GRAY); 

        JScrollPane scrollPane = new JScrollPane(servicePackagesTable);
        scrollPane.setPreferredSize(new Dimension(800, 180)); 
        
        this.setLayout(new BorderLayout(10, 10)); 
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(backButton);
        
        this.add(scrollPane, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH); 
    }

   /**
     * Létrehozza a teljes táblázatmodellt a Csomag adatokból.
     * Ez fut le az inicializáláskor és a frissítéskor is.
     * @return Az aktuális csomag adatokat tartalmazó DefaultTableModel.
     */
    private DefaultTableModel createTableModel() {
        String[] columnNames = {"Csomag neve", "Kedvezmény típusa", "Kedvezmény részletei"};
        Alap alapCsomag = (Alap) Csomag.ALAP;
        Komfort komfortCsomag = (Komfort) Csomag.KOMFORT;
        Premium premiumCsomag = (Premium) Csomag.PREMIUM;
        
        String alkatresz = String.valueOf((int)(alapCsomag.getAlapkedv() * 100)) + "%"; 
        String munkaperc = String.valueOf(komfortCsomag.getKritikusPercek()); 
        String munkadij = String.valueOf((int)(komfortCsomag.getMunkadijSzorzo() * 100)) + "%";
        String vegosszeg = String.valueOf((int)(premiumCsomag.getVegosszegKedv() * 100)) + "%";

        Object[][] data = {
            {"Alap Csomag", 
             "Alkatrész kedvezmény", 
             "Az alkatrészek árának a " + alkatresz + "-a kedvezményes."},
            
            {"Komfort Csomag", 
             "Munkadíj csökkentés", 
             munkaperc + " perc munka után " + munkadij + "-kal csökken a munkadíj."},
            
            {"Prémium Csomag", 
             "Végösszeg kedvezmény", 
             vegosszeg + " kedvezmény a teljes végösszegre."}
        };

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        return model;
    }

    /**
     * Frissíti a táblázat tartalmát a Csomagok adataiból.
     */
    public void refreshTableData() {
        DefaultTableModel newModel = createTableModel(); 
        servicePackagesTable.setModel(newModel); 
        repaint(); 
    } 
}