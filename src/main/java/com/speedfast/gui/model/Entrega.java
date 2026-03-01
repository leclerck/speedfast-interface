package com.speedfast.gui.model;

import java.sql.Time;
import java.sql.Date;

/**
 * Modelo que representa una entrega: asocia un pedido con un repartidor,
 * fecha y hora de entrega.
 */
public class Entrega {

    private int idEntrega;
    private int idPedido;
    private int idRepartidor;
    private Date fechaEntrega;
    private Time horaEntrega;

    public Entrega(int idEntrega, int idPedido, int idRepartidor, Date fechaEntrega, Time horaEntrega) {
        this.idEntrega = idEntrega;
        this.idPedido = idPedido;
        this.idRepartidor = idRepartidor;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
    }

    public Entrega(int idPedido, int idRepartidor, Date fechaEntrega, Time horaEntrega) {
        this.idPedido = idPedido;
        this.idRepartidor = idRepartidor;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
    }

    public int getIdEntrega() {
        return idEntrega;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdRepartidor() {
        return idRepartidor;
    }

    public void setIdRepartidor(int idRepartidor) {
        this.idRepartidor = idRepartidor;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Time getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(Time horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public Object[] toArray() {
        return new Object[] { idEntrega, idPedido, idRepartidor, fechaEntrega, horaEntrega };
    }

}
