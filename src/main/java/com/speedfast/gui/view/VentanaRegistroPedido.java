package com.speedfast.gui.view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import com.speedfast.gui.controller.PedidoDAO;
import com.speedfast.gui.model.Pedido;

public class VentanaRegistroPedido extends JFrame {

    private JTextField txtDireccion;
    private JComboBox<String> cmbTipo;
    private JButton btnRegistrarPedido;

    private static final int DEFAULT_WIDTH = 400;
    private static final int DEFAULT_HEIGHT = 200;

    public VentanaRegistroPedido() {
        setTitle("Speedfast - Registro de Pedido");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2));

        // crear los componentes
        add(new JLabel("Dirección:"));
        add(txtDireccion = new JTextField());
        add(new JLabel("Tipo:"));
        add(cmbTipo = new JComboBox<String>(new String[] { "Comida", "Encomienda", "Express" }));

        // boton de registrar pedido
        add(new JLabel(""));
        add(btnRegistrarPedido = new JButton("Registrar Pedido"));
        btnRegistrarPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarPedido();
            }
        });

    }

    private void registrarPedido() {

        if (!validarCampos()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            pedidoDAO.insertarPedido(new Pedido(txtDireccion.getText().trim(),
                    cmbTipo.getSelectedItem().toString(), "PENDIENTE"));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al registrar el pedido: " + e.getMessage());
        }

        mostrarMensajeConfirmacion();
        txtDireccion.setText("");
        cmbTipo.setSelectedIndex(-1);
        dispose();
    }

    public boolean validarCampos() {
        return !txtDireccion.getText().isEmpty()
                && !cmbTipo.getSelectedItem().toString().isEmpty();
    }


    public void mostrarMensajeConfirmacion() {
        JOptionPane.showMessageDialog(this, "Pedido agregado correctamente");
    }

}
