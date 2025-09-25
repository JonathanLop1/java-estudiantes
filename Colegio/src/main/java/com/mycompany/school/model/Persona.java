package com.school.model;

public abstract class Persona {
    protected int id;
    protected String nombre;

    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Persona(String nombre) {
        this(-1, nombre);
    }

    public String getNombre() { return nombre; }
    public int getId() { return id; }

    public abstract String getRol();

    @Override
    public String toString() {
        return nombre + " (" + getRol() + ")";
    }
}
