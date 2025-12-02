package com.example;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.*; // Importáljuk az összes AWT osztályt (BorderLayout, Dimension, stb.)

public class CsomagManipulacio extends JPanel {
    private final JTextField alaptxt; 
    private final JTextField komforttxt1;
    private final JTextField komforttxt2;
    private final JTextField premiumtxt; 
    private final JButton confirmSaveButton;
    private final JButton backButton; 

    public CsomagManipulacio(ActionListener backAction, ActionListener confirmSaveAction) {
        // Inicializáljuk a mezőket
        this.alaptxt = new JTextField("5"); // Kezdeti értékek a könnyebb teszteléshez
        this.komforttxt1 = new JTextField("60");
        this.komforttxt2 = new JTextField("50");
        this.premiumtxt = new JTextField("15");
        this.confirmSaveButton = new JButton("Mentés");
        this.backButton = new JButton("Vissza");
        
        initComponents(backAction, confirmSaveAction);
    }

    private void initComponents(ActionListener backAction, ActionListener confirmSaveAction) {
        
        // --- Action Listenerek ---
        backButton.addActionListener(backAction);
        confirmSaveButton.addActionListener(confirmSaveAction);

        // --- ELRENDEZÉS: A FŐ PANEL BOX LAYOUT-RA VÁLTVA (FÜGGŐLEGES) ---
        // A panelek egymás alá kerülnek (Y_AXIS)
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); 
        
        // --- 1. KOMPONENS BEÁLLÍTÁSA ---
        
        // Méret beállítása: A JTextField-nél a setColumns() metódust használjuk, 
        // hogy a szélesség 30 karakternek feleljen meg.
        Dimension fieldSize = new Dimension(150, 30); 
    
    alaptxt.setPreferredSize(fieldSize);
    alaptxt.setMaximumSize(fieldSize);
    
    komforttxt1.setPreferredSize(fieldSize);
    komforttxt1.setMaximumSize(fieldSize);
    
    komforttxt2.setPreferredSize(fieldSize);
    komforttxt2.setMaximumSize(fieldSize);
    
    premiumtxt.setPreferredSize(fieldSize);
    premiumtxt.setMaximumSize(fieldSize);
        
        alaptxt.setAlignmentX(Component.CENTER_ALIGNMENT);
        komforttxt1.setAlignmentX(Component.CENTER_ALIGNMENT);
        komforttxt2.setAlignmentX(Component.CENTER_ALIGNMENT);
        premiumtxt.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmSaveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);


        // --- 2. KOMPONENSEK HOZZÁADÁSA ---
        
        this.add(Box.createVerticalStrut(30)); // Felső margó
        
        this.add(alaptxt);
        this.add(Box.createVerticalStrut(10)); // Térköz
        
        this.add(komforttxt1);
        this.add(Box.createVerticalStrut(10));
        
        this.add(komforttxt2);
        this.add(Box.createVerticalStrut(10));
        
        this.add(premiumtxt);
        this.add(Box.createVerticalStrut(30)); // Térköz a gombok előtt

        // Gombok beillesztése egy FLOWLAYOUT-os segédpanelbe
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 100  ));
        buttonPanel.add(confirmSaveButton);
        buttonPanel.add(backButton);
        
        // A gombpanelt is be kell illeszteni a fő BoxLayout-ba
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    // --- VISSZAÁLLÍTOTT paintComponent METÓDUS (Címkék rajzolása) ---
    // A feliratokat most a szövegmezőknél lévő Y koordinátákhoz kell igazítani.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int szelesseg=getWidth();
        int magassag=getHeight();
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.DARK_GRAY);
        Font eredeti=getFont();
        Font felkover=eredeti.deriveFont(Font.BOLD,12f);
        setFont(felkover);
        String alapk="Alap kedvezmény (%):";
        g2d.drawString(alapk, szelesseg/2-alapk.length()*11-10, 50);
        String konfort1="Komfort kritikus percek:";
        g2d.drawString(konfort1, szelesseg/2-alapk.length()*11-10, 50+40);
        String konfort2="Komfort százalék (%):";
        g2d.drawString(konfort2, szelesseg/2-alapk.length()*11-10, 50+40*2);
        String premiumk="Prémium kedvezmény (%):";
        g2d.drawString(premiumk, szelesseg/2-alapk.length()*11-10, 50+40*3);
    }
    
    /**
     * @return Az Alap csomag alkatrész kedvezményének mértékét (double, pl. 0.05).
     */
    public String getAlapSzorzo() {
        return alaptxt.getText();
    }

    /**
     * @return A Komfort csomag kritikus perceinek számát (int, pl. 60 perc).
     */
    public String getKomfortKritikusPercek() {
            return komforttxt1.getText();
    }

    /**
     * @return A Komfort csomag munkadíj kedvezményének szorzóját (double, pl. 0.50).
     */
    public String getKomfortSzorzo() {
        return komforttxt2.getText();

    }
    
    /**
     * @return A Prémium csomag végösszeg kedvezményének szorzóját (double, pl. 0.15).
     */
    public String getPremiumSzorzo() {
        return premiumtxt.getText();
    }

    // --- (A paintComponent metódus változatlanul a helyén marad) ---
}
