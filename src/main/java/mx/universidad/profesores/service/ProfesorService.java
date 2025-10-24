package mx.universidad.profesores.service;

import mx.universidad.profesores.entity.Profesor;
import mx.universidad.profesores.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    public List<Profesor> obtenerTodos() {
        System.out.println("Entró al controlador");
        return profesorRepository.findAll();
    }

    public Profesor obtenerPorId(String id) {
        return profesorRepository.findById(id).orElse(null);
    }
}
