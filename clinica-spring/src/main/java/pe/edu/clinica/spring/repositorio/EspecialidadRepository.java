package pe.edu.clinica.spring.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.clinica.spring.modelo.Especialidad;

public interface EspecialidadRepository extends JpaRepository<Especialidad, Integer> {
}
