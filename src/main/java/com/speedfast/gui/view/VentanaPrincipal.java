package com.speedfast.gui.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Dimension;

/**
 * Ventana principal de la aplicación. Muestra el menú con acceso
 * a la gestión de pedidos, entregas y repartidores.
 */
public class VentanaPrincipal extends JFrame {

    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private JPanel panelPrincipal;
    private JButton btnGestionarPedidos;
    private JButton btnGestionarEntregas;
    private JButton btnGestionarRepartidores;

    public VentanaPrincipal() {

        panelPrincipal = new JPanel();
        setContentPane(panelPrincipal);
        setTitle("Speedfast - Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        
        // Add panels and components here
        btnGestionarPedidos = new JButton("Gestionar Pedidos");
        btnGestionarEntregas = new JButton("Gestionar Entregas");
        btnGestionarRepartidores = new JButton("Gestionar Repartidores");
        //agregar los botones al panel
        panelPrincipal.add(btnGestionarPedidos);
        panelPrincipal.add(btnGestionarEntregas);
        panelPrincipal.add(btnGestionarRepartidores);
        //agregar el listener a los botones
        btnGestionarPedidos.addActionListener(e -> new VentanaPedidos().setVisible(true));
        btnGestionarEntregas.addActionListener(e -> new VentanaEntregas().setVisible(true));
        btnGestionarRepartidores.addActionListener(e -> new VentanaRepartidores().setVisible(true));
    }
}
