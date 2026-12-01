package pe.edu.clinica.dao;

import pe.edu.clinica.modelo.Cita;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO implements CrudDAO<Cita> {

    private static final String SELECT_BASE =
            "SELECT c.id, c.paciente_id, c.medico_id, c.fecha, c.hora, c.estado, c.motivo, " +
            "       p.nombres AS paciente_nombre, m.nombres AS medico_nombre " +
            "FROM cita c " +
            "JOIN paciente p ON p.id = c.paciente_id " +
            "JOIN medico   m ON m.id = c.medico_id ";

    @Override
    public List<Cita> listar() throws SQLException {
        List<Cita> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY c.fecha DESC, c.hora";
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
    public Cita buscar(int id) throws SQLException {
        String sql = SELECT_BASE + "WHERE c.id = ?";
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
    public void guardar(Cita c) throws SQLException {
        if (existeConflicto(c.getMedicoId(), c.getFecha(), c.getHora(), c.getId())) {
            throw new SQLException("Ese médico ya tiene una cita en esa fecha y hora.");
        }
        if (c.getId() == 0) {
            String sql = "INSERT INTO cita (paciente_id, medico_id, fecha, hora, estado, motivo) " +
                         "VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, c.getPacienteId());
                ps.setInt(2, c.getMedicoId());
                ps.setString(3, c.getFecha());
                ps.setString(4, c.getHora());
                ps.setString(5, c.getEstado());
                ps.setString(6, c.getMotivo());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE cita SET paciente_id = ?, medico_id = ?, fecha = ?, hora = ?, " +
                         "estado = ?, motivo = ? WHERE id = ?";
            try (Connection cn = Conexion.get();
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, c.getPacienteId());
                ps.setInt(2, c.getMedicoId());
                ps.setString(3, c.getFecha());
                ps.setString(4, c.getHora());
                ps.setString(5, c.getEstado());
                ps.setString(6, c.getMotivo());
                ps.setInt(7, c.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cita WHERE id = ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /** Regla de negocio: un médico no puede tener dos citas vigentes a la misma hora. */
    public boolean existeConflicto(int medicoId, String fecha, String hora, int idExcluir) throws SQLException {
        String sql = "SELECT COUNT(*) FROM cita " +
                     "WHERE medico_id = ? AND fecha = ? AND hora = ? " +
                     "AND estado <> 'CANCELADA' AND id <> ?";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, medicoId);
            ps.setString(2, fecha);
            ps.setString(3, hora);
            ps.setInt(4, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /** Horas ya ocupadas por un médico en una fecha (las canceladas liberan el cupo). */
    public List<String> horasOcupadas(int medicoId, String fecha) throws SQLException {
        List<String> horas = new ArrayList<>();
        String sql = "SELECT hora FROM cita WHERE medico_id = ? AND fecha = ? AND estado <> 'CANCELADA'";
        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, medicoId);
            ps.setString(2, fecha);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String h = rs.getString("hora");
                    horas.add(h.length() >= 5 ? h.substring(0, 5) : h);
                }
            }
        }
        return horas;
    }

    /** Consulta con filtros usada por el endpoint AJAX de búsqueda. */
    public List<Cita> buscarFiltro(String texto, String estado) throws SQLException {
        List<Cita> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(SELECT_BASE);
        sql.append("WHERE (p.nombres LIKE ? OR p.dni LIKE ? OR m.nombres LIKE ?) ");
        boolean filtrarEstado = estado != null && !estado.trim().isEmpty();
        if (filtrarEstado) {
            sql.append("AND c.estado = ? ");
        }
        sql.append("ORDER BY c.fecha DESC, c.hora LIMIT 100");

        try (Connection cn = Conexion.get();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {
            String patron = "%" + (texto == null ? "" : texto.trim()) + "%";
            ps.setString(1, patron);
            ps.setString(2, patron);
            ps.setString(3, patron);
            if (filtrarEstado) {
                ps.setString(4, estado);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    private Cita mapear(ResultSet rs) throws SQLException {
        Cita c = new Cita();
        c.setId(rs.getInt("id"));
        c.setPacienteId(rs.getInt("paciente_id"));
        c.setMedicoId(rs.getInt("medico_id"));
        c.setFecha(rs.getString("fecha"));
        c.setHora(rs.getString("hora"));
        c.setEstado(rs.getString("estado"));
        c.setMotivo(rs.getString("motivo"));
        c.setPacienteNombre(rs.getString("paciente_nombre"));
        c.setMedicoNombre(rs.getString("medico_nombre"));
        return c;
    }
}
