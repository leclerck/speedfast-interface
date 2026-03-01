package com.speedfast.gui.view;

import com.speedfast.gui.controller.EntregaDAO;
import com.speedfast.gui.controller.PedidoDAO;
import com.speedfast.gui.model.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.sql.SQLException;

/**
 * Ventana para gestionar pedidos (listar, crear, editar, eliminar).
 * Incluye filtros por tipo y estado.
 */
public class VentanaPedidos extends JFrame {

    private PedidoDAO pedidoDAO;
    private EntregaDAO entregaDAO;
    private DefaultTableModel modeloTabla;
    private JTable tablaPedidos;
    private JPanel panelCards;
    private CardLayout cardLayout;

    private JTextField txtDireccion;
    private JComboBox<String> cmbTipo;
    private JComboBox<String> cmbEstado;
    private JButton btnGuardar;
    private JButton btnCancelar;

    private Integer pedidoEnEdicion; // null = crear, non-null = editar

    private JComboBox<String> cmbFiltroEstado;
    private JComboBox<String> cmbFiltroTipo;
    private static final String TODOS = "Todos";

    private static final String[] TIPOS = { "Comida", "Encomienda", "Express" };
    private static final String[] ESTADOS = { "PENDIENTE", "EN CAMINO", "ENTREGADO" };
    private static final int DEFAULT_WIDTH = 600;
    private static final int DEFAULT_HEIGHT = 450;

    public VentanaPedidos() {
        pedidoDAO = new PedidoDAO();
        entregaDAO = new EntregaDAO();
        pedidoEnEdicion = null;
        setTitle("Speedfast - Gestión de Pedidos");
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

        // Panel de filtros
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltros.add(new JLabel("Estado:"));
        cmbFiltroEstado = new JComboBox<>(crearOpcionesConTodos(ESTADOS));
        cmbFiltroEstado.addActionListener(e -> mostrarPedidos());
        panelFiltros.add(cmbFiltroEstado);
        panelFiltros.add(new JLabel("Tipo:"));
        cmbFiltroTipo = new JComboBox<>(crearOpcionesConTodos(TIPOS));
        cmbFiltroTipo.addActionListener(e -> mostrarPedidos());
        panelFiltros.add(cmbFiltroTipo);
        panel.add(panelFiltros, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Dirección", "Tipo", "Estado" }) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // todas las celdas son de solo lectura
            }
        };
        tablaPedidos = new JTable(modeloTabla);
        tablaPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tablaPedidos);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevo.addActionListener(e -> abrirFormularioNuevo());
        btnEditar.addActionListener(e -> abrirFormularioEditar());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnRefrescar.addActionListener(e -> mostrarPedidos());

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

        panel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        txtDireccion = new JTextField(25);
        panel.add(txtDireccion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        cmbTipo = new JComboBox<>(TIPOS);
        panel.add(cmbTipo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        cmbEstado = new JComboBox<>(ESTADOS);
        panel.add(cmbEstado, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardarPedido());
        btnCancelar.addActionListener(e -> mostrarLista());
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panel.add(panelBotones, gbc);

        return panel;
    }

    private void abrirFormularioNuevo() {
        pedidoEnEdicion = null;
        txtDireccion.setText("");
        cmbTipo.setSelectedIndex(0);
        cmbEstado.setSelectedItem("PENDIENTE");
        cardLayout.show(panelCards, "formulario");
    }

    private void abrirFormularioEditar() {
        int row = tablaPedidos.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido para editar.");
            return;
        }
        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        String direccion = (String) modeloTabla.getValueAt(row, 1);
        String tipo = (String) modeloTabla.getValueAt(row, 2);
        String estado = (String) modeloTabla.getValueAt(row, 3);

        pedidoEnEdicion = id;
        txtDireccion.setText(direccion);
        cmbTipo.setSelectedItem(tipo);
        cmbEstado.setSelectedItem(estado);
        cardLayout.show(panelCards, "formulario");
    }

    private void guardarPedido() {
        if (!validarCampos()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.");
            return;
        }
        String direccion = txtDireccion.getText().trim();
        String tipo = (String) cmbTipo.getSelectedItem();
        String estado = (String) cmbEstado.getSelectedItem();

        try {
            if (pedidoEnEdicion == null) {
                pedidoDAO.insertarPedido(new Pedido(direccion, tipo, estado));
                JOptionPane.showMessageDialog(this, "Pedido registrado correctamente.");
            } else {
                Pedido pedido = new Pedido(pedidoEnEdicion, direccion, tipo, estado);
                pedidoDAO.actualizarPedido(pedido);
                JOptionPane.showMessageDialog(this, "Pedido actualizado correctamente.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            return;
        }
        mostrarPedidos();
        mostrarLista();
    }

    private void eliminarSeleccionado() {
        int row = tablaPedidos.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido para eliminar.");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este pedido?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;

        Integer id = (Integer) modeloTabla.getValueAt(row, 0);
        String direccion = (String) modeloTabla.getValueAt(row, 1);
        String tipo = (String) modeloTabla.getValueAt(row, 2);
        String estado = (String) modeloTabla.getValueAt(row, 3);
        Pedido pedido = new Pedido(id, direccion, tipo, estado);

        try {
            if (entregaDAO.existeEntregaConPedido(id)) {
                JOptionPane.showMessageDialog(this,
                        "No se puede eliminar: este pedido está referenciado por una o más entregas.",
                        "Error de integridad",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            pedidoDAO.eliminarPedido(pedido);
            JOptionPane.showMessageDialog(this, "Pedido eliminado correctamente.");
            mostrarPedidos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private boolean validarCampos() {
        return !txtDireccion.getText().trim().isEmpty()
                && cmbTipo.getSelectedItem() != null
                && cmbEstado.getSelectedItem() != null;
    }

    private String[] crearOpcionesConTodos(String[] opciones) {
        String[] conTodos = new String[opciones.length + 1];
        conTodos[0] = TODOS;
        System.arraycopy(opciones, 0, conTodos, 1, opciones.length);
        return conTodos;
    }

    private void mostrarPedidos() {
        try {
            List<Pedido> pedidos = pedidoDAO.listarTodos();
            String filtroEstado = (String) cmbFiltroEstado.getSelectedItem();
            String filtroTipo = (String) cmbFiltroTipo.getSelectedItem();

            modeloTabla.setRowCount(0);
            for (Pedido p : pedidos) {
                boolean coincideEstado = TODOS.equals(filtroEstado) || filtroEstado.equals(p.getEstado());
                boolean coincideTipo = TODOS.equals(filtroTipo) || filtroTipo.equals(p.getTipo());
                if (coincideEstado && coincideTipo) {
                    modeloTabla.addRow(p.toArray());
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar pedidos: " + e.getMessage());
        }
    }

    private void mostrarLista() {
        mostrarPedidos();
        cardLayout.show(panelCards, "lista");
    }
}
