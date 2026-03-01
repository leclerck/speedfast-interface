package com.speedfast.gui.view;

import com.speedfast.gui.controller.EntregaDAO;
import com.speedfast.gui.controller.PedidoDAO;
import com.speedfast.gui.controller.RepartidorDAO;
import com.speedfast.gui.model.Entrega;
import com.speedfast.gui.model.Pedido;
import com.speedfast.gui.model.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JSpinner.DateEditor;
import javax.swing.DefaultComboBoxModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;
import java.sql.SQLException;
import java.sql.Time;

/**
 * Ventana para gestionar entregas (listar, crear, editar, eliminar).
 * Asocia pedidos con repartidores, fecha y hora de entrega.
 */
public class VentanaEntregas extends JFrame {

    private EntregaDAO entregaDAO;
    private PedidoDAO pedidoDAO;
    private RepartidorDAO repartidorDAO;
    private DefaultTableModel modeloTabla;
    private JTable tablaEntregas;
    private JPanel panelCards;
    private CardLayout cardLayout;

    private JComboBox<Pedido> cmbPedido;
    private JComboBox<Repartidor> cmbRepartidor;
    private JSpinner spinnerFechaEntrega;
    private JSpinner spinnerHoraEntrega;
    private JButton btnGuardar;
    private JButton btnCancelar;

    private Integer entregaEnEdicion; // null = crear, non-null = editar


    private static final int DEFAULT_WIDTH = 600;
    private static final int DEFAULT_HEIGHT = 450;

    public VentanaEntregas() {
        entregaDAO = new EntregaDAO();
        pedidoDAO = new PedidoDAO();
        repartidorDAO = new RepartidorDAO();
        entregaEnEdicion = null;
        setTitle("Speedfast - Gestión de Entregas");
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

        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "ID Pedido", "ID Repartidor", "Fecha de Entrega", "Hora de Entrega" }) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // todas las celdas son de solo lectura
            }
        };
        tablaEntregas = new JTable(modeloTabla);
        tablaEntregas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tablaEntregas);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNuevaEntrega = new JButton("Nueva Entrega");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevaEntrega.addActionListener(e -> abrirFormularioNuevo());
        btnEditar.addActionListener(e -> abrirFormularioEditar());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnRefrescar.addActionListener(e -> mostrarEntregas());

        panelBotones.add(btnNuevaEntrega);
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

        panel.add(new JLabel("Pedido:"), gbc);
        gbc.gridx = 1;
        cmbPedido = new JComboBox<>();
        cargarComboPedidos();
        panel.add(cmbPedido, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Repartidor:"), gbc);
        gbc.gridx = 1;
        cmbRepartidor = new JComboBox<>();
        cargarComboRepartidores();
        panel.add(cmbRepartidor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Fecha de Entrega:"), gbc);
        gbc.gridx = 1;
        spinnerFechaEntrega = new JSpinner(new SpinnerDateModel());
        spinnerFechaEntrega.setEditor(new DateEditor(spinnerFechaEntrega, "dd/MM/yyyy"));
        panel.add(spinnerFechaEntrega, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Hora de Entrega:"), gbc);
        gbc.gridx = 1;
        spinnerHoraEntrega = new JSpinner(new SpinnerDateModel());
        spinnerHoraEntrega.setEditor(new DateEditor(spinnerHoraEntrega, "HH:mm"));
        panel.add(spinnerHoraEntrega, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardarEntrega());
        btnCancelar.addActionListener(e -> mostrarLista());
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panel.add(panelBotones, gbc);

        return panel;
    }

    private void cargarComboPedidos() {
        try {
            List<Pedido> pedidos = pedidoDAO.listarTodos();
            cmbPedido.setModel(new DefaultComboBoxModel<>(pedidos.toArray(new Pedido[0])));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar pedidos: " + e.getMessage());
        }
    }

    private void cargarComboRepartidores() {
        try {
            List<Repartidor> repartidores = repartidorDAO.listarTodos();
            cmbRepartidor.setModel(new DefaultComboBoxModel<>(repartidores.toArray(new Repartidor[0])));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar repartidores: " + e.getMessage());
        }
    }

    private void abrirFormularioNuevo() {
        entregaEnEdicion = null;
        cargarComboPedidos();
        cargarComboRepartidores();
        if (cmbPedido.getItemCount() > 0) cmbPedido.setSelectedIndex(0);
        if (cmbRepartidor.getItemCount() > 0) cmbRepartidor.setSelectedIndex(0);
        spinnerFechaEntrega.setValue(new java.util.Date());
        spinnerHoraEntrega.setValue(new java.util.Date());
        cardLayout.show(panelCards, "formulario");
    }

    private void abrirFormularioEditar() {
        int row = tablaEntregas.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una entrega para editar.");
            return;
        }
        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        Integer idPedido = (Integer) modeloTabla.getValueAt(row, 1);
        Integer idRepartidor = (Integer) modeloTabla.getValueAt(row, 2);
        Object fechaVal = modeloTabla.getValueAt(row, 3);
        Object horaVal = modeloTabla.getValueAt(row, 4);

        entregaEnEdicion = id;
        cargarComboPedidos();
        cargarComboRepartidores();
        seleccionarPedidoPorId(idPedido);
        seleccionarRepartidorPorId(idRepartidor);
        if (fechaVal != null) spinnerFechaEntrega.setValue(fechaVal);
        if (horaVal != null) spinnerHoraEntrega.setValue(horaVal);
        cardLayout.show(panelCards, "formulario");
    }

    private void seleccionarPedidoPorId(int id) {
        for (int i = 0; i < cmbPedido.getItemCount(); i++) {
            if (cmbPedido.getItemAt(i).getIdPedido() == id) {
                cmbPedido.setSelectedIndex(i);
                return;
            }
        }
    }

    private void seleccionarRepartidorPorId(int id) {
        for (int i = 0; i < cmbRepartidor.getItemCount(); i++) {
            if (cmbRepartidor.getItemAt(i).getIdRepartidor() == id) {
                cmbRepartidor.setSelectedIndex(i);
                return;
            }
        }
    }

    private void guardarEntrega() {
        if (!validarCampos()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        Pedido pedido = (Pedido) cmbPedido.getSelectedItem();
        Repartidor repartidor = (Repartidor) cmbRepartidor.getSelectedItem();
        java.util.Date fechaUtil = (java.util.Date) spinnerFechaEntrega.getValue();
        java.util.Date horaUtil = (java.util.Date) spinnerHoraEntrega.getValue();
        Date fechaEntrega = fechaUtil != null ? new Date(fechaUtil.getTime()) : null;
        Time horaEntrega = horaUtil != null ? new Time(horaUtil.getTime()) : null;

        try {
            if (entregaEnEdicion == null) {
                entregaDAO.insertarEntrega(new Entrega(pedido.getIdPedido(), repartidor.getIdRepartidor(), fechaEntrega, horaEntrega));
                JOptionPane.showMessageDialog(this, "Entrega registrada correctamente.");
            } else {
                Entrega entrega = new Entrega(entregaEnEdicion, pedido.getIdPedido(), repartidor.getIdRepartidor(), fechaEntrega, horaEntrega);
                entregaDAO.actualizarEntrega(entrega);
                JOptionPane.showMessageDialog(this, "Entrega actualizada correctamente.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            return;
        }
        mostrarEntregas();
        mostrarLista();
    }

    private void eliminarSeleccionado() {
        int row = tablaEntregas.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una entrega para eliminar.");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar esta entrega?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;

        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        Integer idPedido = (Integer) modeloTabla.getValueAt(row, 1);
        Integer idRepartidor = (Integer) modeloTabla.getValueAt(row, 2);
        Date fechaEntrega = (Date) modeloTabla.getValueAt(row, 3);
        Time horaEntrega = (Time) modeloTabla.getValueAt(row, 4);
        Entrega entrega = new Entrega(id, idPedido, idRepartidor, fechaEntrega, horaEntrega);

        try {
            entregaDAO.eliminarEntrega(entrega);
            JOptionPane.showMessageDialog(this, "Entrega eliminada correctamente.");
            mostrarEntregas();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private boolean validarCampos() {
        return cmbPedido.getSelectedItem() != null
                && cmbRepartidor.getSelectedItem() != null
                && spinnerFechaEntrega.getValue() != null
                && spinnerHoraEntrega.getValue() != null;
    }

    private void mostrarEntregas() {
        try {
            List<Entrega> entregas = entregaDAO.listarTodas();
            modeloTabla.setRowCount(0);
            for (Entrega e : entregas) {
                modeloTabla.addRow(e.toArray());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar entregas: " + e.getMessage());
        }
    }

    private void mostrarLista() {
        mostrarEntregas();
        cardLayout.show(panelCards, "lista");
    }
}
