package pe.edu.clinica.spring.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.clinica.spring.modelo.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}
