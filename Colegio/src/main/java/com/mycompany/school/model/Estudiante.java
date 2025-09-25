package com.mycompany.modelo;

public class Estudiante {
    private int id;
    private String nombre;

    // Constructor con ID (cuando vienes de la BD)
    public Estudiante(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Constructor sin ID (cuando lo creas antes de guardar en la BD)
    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    // 🔧 Nuevo: para cuando necesitas asignar el ID después de insertar en la BD
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
