package com.school.dao;

import com.school.model.Profesor;
import com.school.ConexionBD;
import java.sql.*;
import java.util.*;

public class ProfesorDAO {

    public void insert(Profesor p) {
        String sql = "INSERT INTO profesor (nombre) VALUES (?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, p.getNombre());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                p.setId(rs.getInt(1));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Profesor> getAll() {
        List<Profesor> lista = new ArrayList<>();
        String sql = "SELECT * FROM profesor";
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Profesor(rs.getInt("id"), rs.getString("nombre")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
