package pe.edu.clinica.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * Contrato genérico de persistencia (principio de inversión de dependencias).
 * Los servlets dependen de esta interfaz, no de la implementación JDBC.
 */
public interface CrudDAO<T> {
    List<T> listar() throws SQLException;
    T buscar(int id) throws SQLException;
    void guardar(T entidad) throws SQLException;
    void eliminar(int id) throws SQLException;
}
