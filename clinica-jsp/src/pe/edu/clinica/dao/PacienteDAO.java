package pe.edu.clinica.dao;

import pe.edu.clinica.modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO implements CrudDAO<Paciente> {

    @Override
    public List<Paciente> listar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id, dni, nombres, telefono, correo FROM paciente ORDER BY nombres";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public Paciente buscar(int id) throws SQLException {
        String sql = "SELECT id, dni, nombres, telefono, correo FROM paciente WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void guardar(Paciente p) throws SQLException {
        if (p.getId() == 0) {
            String sql = "INSERT INTO paciente (dni, nombres, telefono, correo) VALUES (?, ?, ?, ?)";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, p.getDni());
                ps.setString(2, p.getNombres());
                ps.setString(3, p.getTelefono());
                ps.setString(4, p.getCorreo());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE paciente SET dni = ?, nombres = ?, telefono = ?, correo = ? WHERE id = ?";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, p.getDni());
                ps.setString(2, p.getNombres());
                ps.setString(3, p.getTelefono());
                ps.setString(4, p.getCorreo());
                ps.setInt(5, p.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM paciente WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Paciente mapear(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();
        p.setId(rs.getInt("id"));
        p.setDni(rs.getString("dni"));
        p.setNombres(rs.getString("nombres"));
        p.setTelefono(rs.getString("telefono"));
        p.setCorreo(rs.getString("correo"));
        return p;
    }
}
