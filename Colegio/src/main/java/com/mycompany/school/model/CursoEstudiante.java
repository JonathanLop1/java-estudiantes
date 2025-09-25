package com.mycompany.modelo;

public class CursoEstudiante {
    private int idCurso;
    private int idEstudiante;
    private double nota1;
    private double nota2;
    private double nota3;

    public CursoEstudiante(int idCurso, int idEstudiante, double nota1, double nota2, double nota3) {
        this.idCurso = idCurso;
        this.idEstudiante = idEstudiante;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public double getPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    @Override
    public String toString() {
        return "CursoEstudiante{" +
                "idCurso=" + idCurso +
                ", idEstudiante=" + idEstudiante +
                ", nota1=" + nota1 +
                ", nota2=" + nota2 +
                ", nota3=" + nota3 +
                ", promedio=" + getPromedio() +
                '}';
    }
}
