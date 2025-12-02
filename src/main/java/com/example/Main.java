package com.example;

import java.awt.EventQueue;

/**
 * A fő belépési pont az autószerviz GUI alkalmazáshoz.
 */
public class Main {
    public static void main(String[] args) {
        //GUI indítása az Event Dispatch Thread-en
        EventQueue.invokeLater(() -> {
            CarServiceGUI frame = new CarServiceGUI();
            frame.setVisible(true);
            
        });
    }
}