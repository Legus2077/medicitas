package pe.edu.clinica.dao;

import pe.edu.clinica.modelo.Medico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO implements CrudDAO<Medico> {

    private static final String SELECT_BASE =
            "SELECT m.id, m.nombres, m.cmp, m.especialidad_id, e.nombre AS especialidad_nombre " +
            "FROM medico m JOIN especialidad e ON e.id = m.especialidad_id ";

    @Override
    public List<Medico> listar() throws SQLException {
        List<Medico> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY m.nombres";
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
    public Medico buscar(int id) throws SQLException {
        String sql = SELECT_BASE + "WHERE m.id = ?";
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
    public void guardar(Medico m) throws SQLException {
        if (m.getId() == 0) {
            String sql = "INSERT INTO medico (nombres, cmp, especialidad_id) VALUES (?, ?, ?)";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, m.getNombres());
                ps.setString(2, m.getCmp());
                ps.setInt(3, m.getEspecialidadId());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE medico SET nombres = ?, cmp = ?, especialidad_id = ? WHERE id = ?";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, m.getNombres());
                ps.setString(2, m.getCmp());
                ps.setInt(3, m.getEspecialidadId());
                ps.setInt(4, m.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM medico WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Medico mapear(ResultSet rs) throws SQLException {
        Medico m = new Medico();
        m.setId(rs.getInt("id"));
        m.setNombres(rs.getString("nombres"));
        m.setCmp(rs.getString("cmp"));
        m.setEspecialidadId(rs.getInt("especialidad_id"));
        m.setEspecialidadNombre(rs.getString("especialidad_nombre"));
        return m;
    }
}
