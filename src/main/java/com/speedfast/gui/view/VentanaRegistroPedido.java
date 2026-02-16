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
import java.util.List;

import com.speedfast.gui.model.Pedido;

public class VentanaRegistroPedido extends JFrame {

    private List<Pedido> pedidos;
    private JTextField txtIdPedido;
    private JTextField txtDireccion;
    private JComboBox<String> cmbTipo;
    private JButton btnRegistrarPedido;

    private static final int DEFAULT_WIDTH = 400;
    private static final int DEFAULT_HEIGHT = 200;

    public VentanaRegistroPedido(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        setTitle("Speedfast - Registro de Pedido");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2));

        // crear los componentes
        add(new JLabel("ID Pedido:"));
        add(txtIdPedido = new JTextField());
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
        agregarPedido(new Pedido(txtIdPedido.getText().trim(), txtDireccion.getText().trim(),
                cmbTipo.getSelectedItem().toString()));

        mostrarMensajeConfirmacion();
        txtIdPedido.setText("");
        txtDireccion.setText("");
        cmbTipo.setSelectedIndex(-1);
        dispose();
    }

    public boolean validarCampos() {
        return !txtIdPedido.getText().isEmpty() && !txtDireccion.getText().isEmpty()
                && !cmbTipo.getSelectedItem().toString().isEmpty();
    }

    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public void mostrarMensajeConfirmacion() {
        JOptionPane.showMessageDialog(this, "Pedido agregado correctamente");
    }

}
