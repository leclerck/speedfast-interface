package com.speedfast.gui.view;

import com.speedfast.gui.model.Pedido;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;

public class VentanaListaPedidos extends JFrame{

    private List<Pedido> pedidos;
    private DefaultTableModel modeloTabla;
    private JButton btnRefrescarTabla;

    private static final int DEFAULT_WIDTH = 500;
    private static final int DEFAULT_HEIGHT = 300;

    public VentanaListaPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        setTitle("Speedfast - Listado de Pedidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //crear los componentes
        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] {"ID", "Dirección", "Tipo"});
        JTable tablaPedidos = new JTable(modeloTabla);
        btnRefrescarTabla = new JButton("Refrescar");

        //crear el panel
        JScrollPane scrollPane = new JScrollPane(tablaPedidos);
        add(scrollPane, BorderLayout.CENTER);
        add(btnRefrescarTabla, BorderLayout.SOUTH);

        mostrarPedidos();

        //refrescar la tabla de pedidos
        btnRefrescarTabla.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPedidos();
            }
        });
    }

    //mostrar los pedidos en la tabla
    public void mostrarPedidos() {
        modeloTabla.setRowCount(0);
        for (Pedido pedido : this.pedidos) {
            modeloTabla.addRow(new Object[] {pedido.getIdPedido(), pedido.getDireccion(), pedido.getTipo()});
        }
    }
}
