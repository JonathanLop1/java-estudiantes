package com.school.dao;

import com.mycompany.modelo.Estudiante;
import com.school.ConexionBD;
import java.sql.*;
import java.util.*;

public class EstudianteDAO {

    public void insert(Estudiante e) {
        String sql = "INSERT INTO estudiante (nombre) VALUES (?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, e.getNombre());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                e.setId(rs.getInt(1));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Estudiante> getAll() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Estudiante(rs.getInt("id"), rs.getString("nombre")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Estudiante getById(int id) {
        String sql = "SELECT * FROM estudiante WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Estudiante(rs.getInt("id"), rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
