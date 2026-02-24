package com.speedfast.gui.model;

import java.time.LocalTime;
import java.time.LocalDateTime;

public class Entrega {

    private int id;
    private int idPedido;
    private int idRepartidor;
    private LocalDateTime fechaEntrega;
    private LocalTime horaEntrega;

    public Entrega(int id, int idPedido, int idRepartidor, LocalDateTime fechaEntrega, LocalTime horaEntrega) {
        this.id = id;
        this.idPedido = idPedido;
        this.idRepartidor = idRepartidor;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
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
    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }
    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    public LocalTime getHoraEntrega() {
        return horaEntrega;
    }
    public void setHoraEntrega(LocalTime horaEntrega) {
        this.horaEntrega = horaEntrega;
    }
    
}
