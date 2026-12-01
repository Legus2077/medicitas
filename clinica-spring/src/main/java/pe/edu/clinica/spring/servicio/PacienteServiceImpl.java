package pe.edu.clinica.spring.servicio;

import org.springframework.stereotype.Service;
import pe.edu.clinica.spring.modelo.Paciente;
import pe.edu.clinica.spring.repositorio.PacienteRepository;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository repositorio;

    public PacienteServiceImpl(PacienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Paciente> listar() {
        return repositorio.findAll();
    }

    @Override
    public Paciente buscar(Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Paciente guardar(Paciente entidad) {
        return repositorio.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
