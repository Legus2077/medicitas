package pe.edu.clinica.spring.servicio;

import pe.edu.clinica.spring.modelo.Cita;
import pe.edu.clinica.spring.modelo.EstadoCita;

import java.time.LocalDate;
import java.util.List;

public interface CitaService extends CrudService<Cita> {

    List<Cita> listar();

    List<Cita> buscar(String texto, EstadoCita estado);

    List<String> horariosLibres(Integer medicoId, LocalDate fecha);
}
