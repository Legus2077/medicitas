package pe.edu.clinica.spring.servicio;

import java.util.List;

/** Contrato común de los mantenimientos (SOLID: inversión de dependencias). */
public interface CrudService<T> {
    List<T> listar();
    T buscar(Integer id);
    T guardar(T entidad);
    void eliminar(Integer id);
}
