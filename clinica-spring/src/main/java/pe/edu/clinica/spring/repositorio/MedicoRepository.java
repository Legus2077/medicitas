package pe.edu.clinica.spring.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.clinica.spring.modelo.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Integer> {
}
