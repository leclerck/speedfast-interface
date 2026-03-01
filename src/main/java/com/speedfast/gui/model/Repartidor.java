package com.speedfast.gui.model;

/**
 * Modelo que representa un repartidor.
 */
public class Repartidor {

    private int idRepartidor;
    private String nombre;


    public Repartidor(String nombre) {
        this.nombre = nombre;
    }

    public Repartidor(int idRepartidor, String nombre) {
        this.idRepartidor = idRepartidor;
        this.nombre = nombre;
    }
    public int getIdRepartidor() {
        return idRepartidor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Object[] toArray() {
        return new Object[] { getIdRepartidor(), getNombre() };
    }

    @Override
    public String toString() {
        return "#" + idRepartidor + " - " + nombre;
    }
}
