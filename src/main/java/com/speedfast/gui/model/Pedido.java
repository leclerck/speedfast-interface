package com.speedfast.gui.model;

/**
 * Modelo que representa un pedido de envío.
 */
public class Pedido {
    private int idPedido;
    private String direccion;
    private String tipo;
    private String estado;

    public Pedido(int idPedido, String direccion, String tipo, String estado) {
        this.idPedido = idPedido;
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Pedido(String direccion, String tipo, String estado) {
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Object[] toArray() {
        return new Object[] { getIdPedido(), getDireccion(), getTipo(), getEstado() };
    }

    @Override
    public String toString() {
        return "#" + getIdPedido() + " - " + getDireccion();
    }
}
