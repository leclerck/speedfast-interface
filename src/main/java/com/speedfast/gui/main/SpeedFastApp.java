package com.speedfast.gui.main;

import com.speedfast.gui.model.Pedido;
import com.speedfast.gui.view.VentanaPrincipal;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;


public class SpeedFastApp {

    public static void main(String[] args) {
        List<Pedido> pedidos = new ArrayList<>();
        
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(pedidos);
            ventanaPrincipal.setVisible(true);
        });
    }
}
