package com.example;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout; // Import a BorderLayout-hoz
import java.awt.FlowLayout;   // Import a FlowLayout-hoz
import java.awt.Dimension;    // Import a Dimension-höz

public class DeletePanel extends JPanel {
    private final JTextField szoveg; 
    private final JButton confirmDeleteButton;
    private final JButton backButton; 

    public DeletePanel(ActionListener backAction, ActionListener confirmDeleteAction) {
        this.szoveg = new JTextField("Törlendő rendszám");
        this.confirmDeleteButton = new JButton("Törlés");
        this.backButton = new JButton("Vissza");
        
        initComponents(backAction, confirmDeleteAction);
    }

    private void initComponents(ActionListener backAction, ActionListener confirmDeleteAction) {
        
        // Action Listenerek Hozzárendelése
        backButton.addActionListener(backAction);
        confirmDeleteButton.addActionListener(confirmDeleteAction);

        // --- ELRENDEZÉS: BorderLayout a fő panelen
        this.setLayout(new BorderLayout());
        
        szoveg.setColumns(30); 
        
        // --- 1. ÉSZAKI PANEL (NORTH): Rendszám beviteli mező
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 100));
        topPanel.add(szoveg);

        // --- 2. DÉLI PANEL (SOUTH): Gombok
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); 
        buttonPanel.add(backButton); 
        buttonPanel.add(confirmDeleteButton);

        this.add(topPanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);
    }
    
    // Getter a rendszám mező tartalmának lekéréséhez
    public String getLicensePlate() {
        return szoveg.getText();
    }
    
    // Metódus a mező tisztításához
    public void clearLicensePlateField() {
        szoveg.setText("");
    }
}