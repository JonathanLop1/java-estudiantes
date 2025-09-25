package com.mycompany.dao;

import com.mycompany.modelo.Curso;
import com.mycompany.modelo.CursoEstudiante;
import com.mycompany.modelo.Estudiante;
import com.school.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
    private final Connection conexion;

    public CursoDAO() throws SQLException {
        this.conexion = ConexionBD.getConnection();
    }

    // Insertar curso
    public void insertar(Curso curso) {
        String sql = "INSERT INTO curso (nombre, id_profesor) VALUES (?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, curso.getNombre());
            stmt.setInt(2, curso.getIdProfesor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar todos los cursos
    public List<Curso> getAll() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                cursos.add(new Curso(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("id_profesor")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cursos;
    }

    // Asignar estudiante a curso con 3 notas
    public void asignarEstudianteConNotas(int idCurso, int idEstudiante, double nota1, double nota2, double nota3) {
        String sql = "INSERT INTO curso_estudiante (id_curso, id_estudiante, nota1, nota2, nota3) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idCurso);
            stmt.setInt(2, idEstudiante);
            stmt.setDouble(3, nota1);
            stmt.setDouble(4, nota2);
            stmt.setDouble(5, nota3);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar estudiantes de un curso con sus notas y promedio
    public List<CursoEstudiante> getEstudiantesPorCurso(int idCurso) {
        List<CursoEstudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso_estudiante WHERE id_curso = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idCurso);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(new CursoEstudiante(
                        rs.getInt("id_curso"),
                        rs.getInt("id_estudiante"),
                        rs.getDouble("nota1"),
                        rs.getDouble("nota2"),
                        rs.getDouble("nota3")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
