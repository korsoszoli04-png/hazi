package com.example;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.FlowLayout; 

public class DeletePanel extends JPanel {
    private final JTextField szoveg; 
    private final JButton confirmDeleteButton;
    private final JButton backButton; 

    /**
     * Konstruktor: Inicializálja a Törlés panelt.
     * @param backAction A Vissza gombhoz rendelt akció (visszaváltás menüre).
     * @param confirmDeleteAction A Törlés gombhoz rendelt akció (törlési logika).
     */
    public DeletePanel(ActionListener backAction, ActionListener confirmDeleteAction) {
        this.szoveg = new JTextField("Törlendő rendszám");
        this.confirmDeleteButton = new JButton("Törlés");
        this.backButton = new JButton("Vissza");
        
        initComponents(backAction, confirmDeleteAction);
    }

    /**
     * Inicializálja a komponenseket és beállítja az elrendezést (BorderLayout).
     * @param backAction A Vissza gombhoz rendelt akció.
     * @param confirmDeleteAction A Törlés gombhoz rendelt akció.
     */
    private void initComponents(ActionListener backAction, ActionListener confirmDeleteAction) {
        
        // Action Listenerek Hozzárendelése
        backButton.addActionListener(backAction);
        confirmDeleteButton.addActionListener(confirmDeleteAction);

        this.setLayout(new BorderLayout());
        
        szoveg.setColumns(30); 
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 100));
        topPanel.add(szoveg);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); 
        buttonPanel.add(backButton); 
        buttonPanel.add(confirmDeleteButton);

        this.add(topPanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);
    }
    
    /**
     * Lekéri a rendszám mező aktuális tartalmát.
     * @return A beviteli mezőben lévő rendszám String formában.
     */
    public String getLicensePlate() {
        return szoveg.getText();
    }
    
    // Metódus a mező tisztításához
    public void clearLicensePlateField() {
        szoveg.setText("");
    }
}