package com.speedfast.gui.main;

import com.speedfast.gui.view.VentanaPrincipal;

import javax.swing.SwingUtilities;


public class SpeedFastApp {

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
            ventanaPrincipal.setVisible(true);
        });
    }
}
