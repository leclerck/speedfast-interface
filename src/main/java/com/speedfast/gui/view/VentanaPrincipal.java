package com.speedfast.gui.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private JPanel panelPrincipal;
    private JButton btnRegistrarPedido;
    private JButton btnListarPedidos;
    private JButton btnEntregarPedido;
    private JButton btnRegistrarRepartidor;
    private JButton btnListarRepartidores;

    public VentanaPrincipal() {

        panelPrincipal = new JPanel();
        setContentPane(panelPrincipal);
        setTitle("Speedfast - Menu Principal	");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        
        // Add panels and components here
        btnRegistrarPedido = new JButton("Registrar Pedido");
        btnListarPedidos = new JButton("Listar Pedidos");
        btnEntregarPedido = new JButton("Entregar Pedido");
        btnRegistrarRepartidor = new JButton("Registrar Repartidor");
        btnListarRepartidores = new JButton("Listar Repartidores");
        //agregar los botones al panel
        panelPrincipal.add(btnRegistrarPedido);
        panelPrincipal.add(btnListarPedidos);
        panelPrincipal.add(btnEntregarPedido);
        panelPrincipal.add(btnRegistrarRepartidor);
        panelPrincipal.add(btnListarRepartidores);
        //agregar el listener a los botones
        btnRegistrarPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaRegistroPedido().setVisible(true);
            }
        });
        btnListarPedidos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaListaPedidos().setVisible(true);
            }
        });
        btnEntregarPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(null, "Próximamente...");
            }
        });
        btnRegistrarRepartidor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaRegistroRepartidor().setVisible(true);
            }
        });
        btnListarRepartidores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaListaRepartidor().setVisible(true);
            }
        });
    }
}
