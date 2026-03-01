package com.speedfast.gui.main;

import com.speedfast.gui.view.VentanaPrincipal;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación Speedfast.
 * Inicia la ventana principal por medio de Swing.
 */
public class SpeedFastApp {

    /**
     * Ejecuta la aplicación. Lanza la ventana principal.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
            ventanaPrincipal.setVisible(true);
        });
    }
}
