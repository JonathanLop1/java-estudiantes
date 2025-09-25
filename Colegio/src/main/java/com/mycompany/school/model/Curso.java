package com.mycompany.modelo;

public class Curso {
    private int id;
    private String nombre;
    private int idProfesor;

    public Curso(int id, String nombre, int idProfesor) {
        this.id = id;
        this.nombre = nombre;
        this.idProfesor = idProfesor;
    }

    public Curso(String nombre, int idProfesor) {
        this.nombre = nombre;
        this.idProfesor = idProfesor;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getIdProfesor() {
        return idProfesor;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", idProfesor=" + idProfesor +
                '}';
    }
}
