package com.speedfast.gui.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import com.speedfast.gui.model.Pedido;

public class VentanaPrincipal extends JFrame {

    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private JPanel panelPrincipal;
    private JButton btnRegistrarPedido;
    private JButton btnListarPedidos;
    private JButton btnEntregarPedido;
    private List<Pedido> pedidos;

    public VentanaPrincipal(List<Pedido> pedidos) {
        this.pedidos = pedidos;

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

        //agregar los botones al panel
        panelPrincipal.add(btnRegistrarPedido);
        panelPrincipal.add(btnListarPedidos);
        panelPrincipal.add(btnEntregarPedido);

        //agregar el listener a los botones
        btnRegistrarPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaRegistroPedido(pedidos).setVisible(true);
            }
        });
        btnListarPedidos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new VentanaListaPedidos(pedidos).setVisible(true);
            }
        });
        btnEntregarPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(null, "Próximamente...");
            }
        });
    }
}
