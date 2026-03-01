package com.speedfast.gui.view;

import com.speedfast.gui.controller.EntregaDAO;
import com.speedfast.gui.controller.RepartidorDAO;
import com.speedfast.gui.model.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.sql.SQLException;

/**
 * Ventana para gestionar repartidores (listar, crear, editar, eliminar).
 */
public class VentanaRepartidores extends JFrame {

    private RepartidorDAO repartidorDAO;
    private EntregaDAO entregaDAO;
    private DefaultTableModel modeloTabla;
    private JTable tablaRepartidores;
    private JPanel panelCards;
    private CardLayout cardLayout;

    private JTextField txtNombre;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private Integer repartidorEnEdicion; // null = crear, non-null = editar

    private static final int DEFAULT_WIDTH = 600;
    private static final int DEFAULT_HEIGHT = 450;

    public VentanaRepartidores() {
        repartidorDAO = new RepartidorDAO();
        entregaDAO = new EntregaDAO();
        repartidorEnEdicion = null;
        setTitle("Speedfast - Gestión de Repartidores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);

        panelCards.add(crearPanelLista(), "lista");
        panelCards.add(crearPanelFormulario(), "formulario");
        add(panelCards, BorderLayout.CENTER);

        mostrarLista();
    }

    private JPanel crearPanelLista() {
        JPanel panel = new JPanel(new BorderLayout());

        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Nombre" }) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // todas las celdas son de solo lectura
            }
        };
        tablaRepartidores = new JTable(modeloTabla);
        tablaRepartidores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tablaRepartidores);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevo.addActionListener(e -> abrirFormularioNuevo());
        btnEditar.addActionListener(e -> abrirFormularioEditar());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnRefrescar.addActionListener(e -> mostrarRepartidores());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRefrescar);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(25);
        panel.add(txtNombre, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardarRepartidor());
        btnCancelar.addActionListener(e -> mostrarLista());
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panel.add(panelBotones, gbc);

        return panel;
    }

    private void abrirFormularioNuevo() {
        repartidorEnEdicion = null;
        txtNombre.setText("");
        cardLayout.show(panelCards, "formulario");
    }

    private void abrirFormularioEditar() {
        int row = tablaRepartidores.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un repartidor para editar.");
            return;
        }
        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        String nombre = (String) modeloTabla.getValueAt(row, 1);

        repartidorEnEdicion = id;
        txtNombre.setText(nombre);
        cardLayout.show(panelCards, "formulario");
    }

    private void guardarRepartidor() {
        if (!validarCampos()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        String nombre = txtNombre.getText().trim();

        try {
            if (repartidorEnEdicion == null) {
                repartidorDAO.insertarRepartidor(new Repartidor(nombre));
                JOptionPane.showMessageDialog(this, "Repartidor registrado correctamente.");
            } else {
                Repartidor repartidor = new Repartidor(repartidorEnEdicion, nombre);
                repartidorDAO.actualizarRepartidor(repartidor);
                JOptionPane.showMessageDialog(this, "Repartidor actualizado correctamente.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            return;
        }
        mostrarRepartidores();
        mostrarLista();
    }

    private void eliminarSeleccionado() {
        int row = tablaRepartidores.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un repartidor para eliminar.");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este repartidor?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;

        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        String nombre = (String) modeloTabla.getValueAt(row, 1);
        Repartidor repartidor = new Repartidor(id, nombre);

        try {
            if (entregaDAO.existeEntregaConRepartidor(id)) {
                JOptionPane.showMessageDialog(this,
                        "No se puede eliminar: este repartidor está referenciado por una o más entregas.",
                        "Error de integridad",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            repartidorDAO.eliminarRepartidor(repartidor);
            JOptionPane.showMessageDialog(this, "Repartidor eliminado correctamente.");
            mostrarRepartidores();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private boolean validarCampos() {
        return !txtNombre.getText().trim().isEmpty();
    }

    private void mostrarRepartidores() {
        try {
            List<Repartidor> repartidores = repartidorDAO.listarTodos();

            modeloTabla.setRowCount(0);
            for (Repartidor r : repartidores) {
                    modeloTabla.addRow(r.toArray());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar repartidores: " + e.getMessage());
        }
    }

    private void mostrarLista() {
        mostrarRepartidores();
        cardLayout.show(panelCards, "lista");
    }
}
