package pe.edu.clinica.spring.servicio;

import org.springframework.stereotype.Service;
import pe.edu.clinica.spring.modelo.Especialidad;
import pe.edu.clinica.spring.repositorio.EspecialidadRepository;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    private final EspecialidadRepository repositorio;

    public EspecialidadServiceImpl(EspecialidadRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Especialidad> listar() {
        return repositorio.findAll();
    }

    @Override
    public Especialidad buscar(Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Especialidad guardar(Especialidad entidad) {
        return repositorio.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
