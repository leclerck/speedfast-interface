package com.speedfast.gui.model;

public class Pedido {
    private String idPedido;
    private String direccion;
    private String tipo;

    public Pedido(String idPedido, String direccion, String tipo) {
        this.idPedido = idPedido;
        this.direccion = direccion;
        this.tipo = tipo;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTipo() {
        return tipo;
    }

    public Object[] toArray() {
        return new Object[] { idPedido, direccion, tipo };
    }
    
    
}
