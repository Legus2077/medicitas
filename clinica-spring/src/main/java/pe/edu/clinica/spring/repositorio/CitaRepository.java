package pe.edu.clinica.spring.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.clinica.spring.modelo.Cita;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    List<Cita> findAllByOrderByFechaDescHoraAsc();

    List<Cita> findByMedico_IdAndFecha(Integer medicoId, LocalDate fecha);

    List<Cita> findByMedico_IdAndFechaAndHora(Integer medicoId, LocalDate fecha, LocalTime hora);
}
