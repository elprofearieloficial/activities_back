package mx.universidad.profesores.controller;

import mx.universidad.profesores.entity.Profesor;
import mx.universidad.profesores.service.ProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    @GetMapping
    public List<Profesor> listarProfesores() {
        return profesorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Profesor obtenerProfesor(@PathVariable String id) {
        return profesorService.obtenerPorId(id);
    }
}

