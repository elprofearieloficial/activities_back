package mx.universidad.actividades.service;



import mx.universidad.actividades.entity.Actividad;

import java.util.List;

public interface ActividadService {
    List<Actividad> findAll();
    Actividad findById(Long id);
    Actividad save(Actividad actividad);
    void deleteById(Long id);
}
