package com.speedfast.gui.view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import com.speedfast.gui.controller.RepartidorDAO;
import com.speedfast.gui.model.Repartidor;

public class VentanaRegistroRepartidor extends JFrame {

    private JTextField txtNombre;
    private JButton btnRegistrarRepartidor;

    private static final int DEFAULT_WIDTH = 400;
    private static final int DEFAULT_HEIGHT = 200;

    public VentanaRegistroRepartidor() {
        setTitle("Speedfast - Registro de Repartidor");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2));

        // crear los componentes
        add(new JLabel("Nombre:"));
        add(txtNombre = new JTextField());

        // boton de registrar repartidor
        add(new JLabel(""));
        add(btnRegistrarRepartidor = new JButton("Registrar Repartidor"));
        btnRegistrarRepartidor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarRepartidor();
            }
        });

    }

    private void registrarRepartidor() {

        if (!validarCampos()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        try {
            RepartidorDAO repartidorDAO = new RepartidorDAO();
            repartidorDAO.insertarRepartidor(new Repartidor(txtNombre.getText().trim()));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al registrar el repartidor: " + e.getMessage());
        }

        mostrarMensajeConfirmacion();
        txtNombre.setText("");
        dispose();
    }

    public boolean validarCampos() {
        return !txtNombre.getText().isEmpty();
    }


    public void mostrarMensajeConfirmacion() {
        JOptionPane.showMessageDialog(this, "Repartidor registrado correctamente");
    }

}
