package pe.edu.clinica.spring.servicio;

import org.springframework.stereotype.Service;
import pe.edu.clinica.spring.modelo.Medico;
import pe.edu.clinica.spring.repositorio.MedicoRepository;

import java.util.List;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository repositorio;

    public MedicoServiceImpl(MedicoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Medico> listar() {
        return repositorio.findAll();
    }

    @Override
    public Medico buscar(Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Medico guardar(Medico entidad) {
        return repositorio.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
