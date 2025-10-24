package mx.universidad.actividades.service;

import mx.universidad.actividades.entity.Actividad;
import mx.universidad.actividades.repository.ActividadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActividadServiceImpl implements ActividadService {

    @Autowired
    private ActividadRepository repository;

    @Override
    public List<Actividad> findAll() {
        return repository.findAll();
    }

    @Override
    public Actividad findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Actividad save(Actividad actividad) {
        return repository.save(actividad);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

