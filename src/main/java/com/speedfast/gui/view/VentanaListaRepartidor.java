package com.speedfast.gui.view;

import com.speedfast.gui.controller.RepartidorDAO;
import com.speedfast.gui.model.Repartidor;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;

public class VentanaListaRepartidor extends JFrame{

    private DefaultTableModel modeloTabla;
    private JButton btnRefrescarTabla;

    private static final int DEFAULT_WIDTH = 500;
    private static final int DEFAULT_HEIGHT = 300;

    public VentanaListaRepartidor() {
        setTitle("Speedfast - Listado de Repartidores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //crear los componentes
        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] {"ID", "Nombre"});
        JTable tablaPedidos = new JTable(modeloTabla);
        btnRefrescarTabla = new JButton("Refrescar");

        //crear el panel
        JScrollPane scrollPane = new JScrollPane(tablaPedidos);
        add(scrollPane, BorderLayout.CENTER);
        add(btnRefrescarTabla, BorderLayout.SOUTH);

        mostrarRepartidores();

        //refrescar la tabla de pedidos
        btnRefrescarTabla.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarRepartidores();
            }
        });
    }

    //mostrar los repartidores en la tabla
    public void mostrarRepartidores() {
        try {
            RepartidorDAO repartidorDAO = new RepartidorDAO();
            List<Repartidor> repartidores = repartidorDAO.listarTodos();
            modeloTabla.setRowCount(0);
            for (Repartidor repartidor : repartidores) {
                modeloTabla.addRow(repartidor.toArray());
            }
            modeloTabla.fireTableDataChanged();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar los repartidores: " + e.getMessage());
        }
    }
}
