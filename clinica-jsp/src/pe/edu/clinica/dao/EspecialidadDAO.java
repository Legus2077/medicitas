package pe.edu.clinica.dao;

import pe.edu.clinica.modelo.Especialidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadDAO implements CrudDAO<Especialidad> {

    @Override
    public List<Especialidad> listar() throws SQLException {
        List<Especialidad> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion FROM especialidad ORDER BY nombre";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Especialidad(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")));
            }
        }
        return lista;
    }

    @Override
    public Especialidad buscar(int id) throws SQLException {
        String sql = "SELECT id, nombre, descripcion FROM especialidad WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Especialidad(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"));
                }
            }
        }
        return null;
    }

    @Override
    public void guardar(Especialidad e) throws SQLException {
        if (e.getId() == 0) {
            String sql = "INSERT INTO especialidad (nombre, descripcion) VALUES (?, ?)";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, e.getNombre());
                ps.setString(2, e.getDescripcion());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE especialidad SET nombre = ?, descripcion = ? WHERE id = ?";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, e.getNombre());
                ps.setString(2, e.getDescripcion());
                ps.setInt(3, e.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM especialidad WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
