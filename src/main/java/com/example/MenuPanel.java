package com.example;

import javax.swing.*;
import java.awt.event.ActionListener;

public class MenuPanel extends JPanel {
    public MenuPanel(ActionListener deleteAction, ActionListener showListCosts, 
                     ActionListener searchClientAction, ActionListener showServicePackageInfoAction, ActionListener showManipulacio,
                     ActionListener showMarkakDiagramAction, ActionListener showMoneyChartAction, 
                     ActionListener showCsomagokDiagramAction) {
        initComponents(deleteAction, showListCosts, searchClientAction, showServicePackageInfoAction, showManipulacio, showMarkakDiagramAction, showMoneyChartAction, showCsomagokDiagramAction);
    }

    private void initComponents(ActionListener deleteAction, ActionListener showListCosts, 
                                ActionListener searchClientAction, ActionListener showServicePackageInfoAction, ActionListener showManipulacio,
                                ActionListener showMarkakDiagramAction, ActionListener showMoneyChartAction,
                                ActionListener showCsomagokDiagramAction) { 
        
        //A gombok létrehozása először ugye csak formalisan (még semmit nem csinálnak)
        JButton deleteClientDataButton = new JButton("Ügyfél és jármű adatainak, valamint a hozzá tartozó szerviznapló törlése ");
        JButton searchClientButton = new JButton("Ügyfél keresése rendszám alapján ");
        JButton listCostsButton = new JButton("Ügyfelek költségeinek listázása a javítások alapján ");
        JButton servicePackageInfoButton = new JButton("Szervizcsomagok ismertetése (Alap, Komfort, Prémium) ");
        JButton servicePackageManageButton = new JButton("Szervizcsomagok manipulációja");
        JButton markakChartButton = new JButton("Autók márkájának eloszlása diagram");
        JButton moneyChartButton = new JButton("Bevétel eloszlása diagram"); 
        JButton csomagokChartButton = new JButton("Csomagok eloszlása diagram");

        //Itt rendeljük hozzá a paraméterként átvett Action Listenereket, itt addjuk hozzájuk a szemantikát
        deleteClientDataButton.addActionListener(deleteAction);
        searchClientButton.addActionListener(searchClientAction);
        listCostsButton.addActionListener(showListCosts);
        servicePackageInfoButton.addActionListener(showServicePackageInfoAction);
        servicePackageManageButton.addActionListener(showManipulacio);
        markakChartButton.addActionListener(showMarkakDiagramAction);
        moneyChartButton.addActionListener(showMoneyChartAction);
        csomagokChartButton.addActionListener(showCsomagokDiagramAction);

        GroupLayout menuLayout = new GroupLayout(this);
        this.setLayout(menuLayout); 

        menuLayout.setHorizontalGroup(
            menuLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(menuLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(deleteClientDataButton, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchClientButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(listCostsButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(servicePackageInfoButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(servicePackageManageButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(markakChartButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(moneyChartButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) 
                    .addComponent(csomagokChartButton, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                )
                .addContainerGap())
        );
        
        menuLayout.setVerticalGroup(
            menuLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(deleteClientDataButton)
                .addGap(18, 18, 18)
                .addComponent(searchClientButton)
                .addGap(18, 18, 18)
                .addComponent(listCostsButton)
                .addGap(18, 18, 18)
                .addComponent(servicePackageInfoButton)
                .addGap(18, 18, 18)
                .addComponent(servicePackageManageButton)
                .addGap(18, 18, 18)
                .addComponent(markakChartButton)
                .addGap(18, 18, 18) 
                .addComponent(moneyChartButton) 
                .addGap(18, 18, 18)
                .addComponent(csomagokChartButton)
                .addContainerGap(57, Short.MAX_VALUE))
        );
    }
}