package com.example;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout; 
import java.awt.FlowLayout;   
import java.awt.Dimension;    
import javax.swing.table.DefaultTableModel;


public class UgyfelKeres extends JPanel {

    private final JTextField szoveg; 
    private final JButton confirmSearchButton;
    private final JButton backButton; 
    private final JTable tabla;
    private final JScrollPane scrollPane; 

    /**
     * Konstruktor: Inicializálja a kereső panelt.
     * @param backAction A Vissza gomb akciója (visszaváltás menüre).
     * @param confirmSearchAction A Keresés gomb akciója (keresési logika).
     */
    public UgyfelKeres(ActionListener backAction, ActionListener confirmSearchAction) {
        this.szoveg = new JTextField("Keresendő rendszám...");
        this.confirmSearchButton = new JButton("Keres");
        this.backButton = new JButton("Vissza");
        
        this.tabla = new JTable();
        this.scrollPane = new JScrollPane(tabla);
        
        initComponents(backAction, confirmSearchAction);
    }

    /**
     * Inicializálja a komponenseket és beállítja az elrendezést.
     * @param backAction A Vissza gombhoz rendelt akció.
     * @param confirmSearchAction A Keresés gombhoz rendelt akció.
     */
    private void initComponents(ActionListener backAction, ActionListener confirmSearchAction) {
        
        backButton.addActionListener(backAction);
        confirmSearchButton.addActionListener(confirmSearchAction);

        this.setLayout(new BorderLayout(15, 15)); 
        szoveg.setColumns(30); 
        
        JPanel searchFieldPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 30)); 
        searchFieldPanel.add(szoveg);

        tabla.setModel(UgyfelModelSeged.createEmptyTableModel()); 
        tabla.setFillsViewportHeight(true); 
        scrollPane.setPreferredSize(new Dimension(500, 150)); 

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); 
        
        buttonPanel.add(confirmSearchButton);
        buttonPanel.add(backButton); 
        
        confirmSearchButton.setPreferredSize(new Dimension(100, 30)); 
        backButton.setPreferredSize(new Dimension(100, 30)); 

        this.add(searchFieldPanel, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);     
        this.add(buttonPanel, BorderLayout.SOUTH);     
    }
    
    /**
     * Lekéri a rendszám mező aktuális tartalmát.
     * @return A beviteli mezőben lévő rendszám String formában.
     */
    public String getLicensePlate() {
        return szoveg.getText();
    }
    /**
     * Lekéri a rendszám mező aktuális tartalmát.
     * @return A beviteli mezőben lévő rendszám String formában.
     */
    public void clearLicensePlateField() {
        szoveg.setText("");
        tabla.setModel(UgyfelModelSeged.createEmptyTableModel()); 
    }
    
   /**
     * Beállítja a táblázat modelljét a keresési eredményekkel.
     * @param model A megjelenítendő adatok (DefaultTableModel).
     */
    public void setResultData(DefaultTableModel model) {
        tabla.setModel(model);
    }
    
}