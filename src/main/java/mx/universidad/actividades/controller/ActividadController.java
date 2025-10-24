package mx.universidad.actividades.controller;

import mx.universidad.actividades.entity.Actividad;
import mx.universidad.actividades.service.ActividadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/actividades")
@CrossOrigin(origins = "*")
public class ActividadController {

    @Autowired
    private ActividadService service;


    @GetMapping
    public List<Actividad> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Actividad getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Actividad create(@RequestBody Actividad actividad) {
        return service.save(actividad);
    }

    @PutMapping("/{id}")
    public Actividad update(@PathVariable Long id, @RequestBody Actividad actividad) {
        actividad.setId(id);
        return service.save(actividad);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }

    @PostMapping("/{id}/imagen")
    public ResponseEntity<String> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            // Crear nombre único
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            String uploadDir = "uploads/actividades/";
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Guardar archivo
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Actualizar la actividad con la ruta
            Actividad actividad = service.findById(id);
            actividad.setImagenUrl("/uploads/actividades/" + fileName); // Ruta relativa para frontend
            service.save(actividad);

            return ResponseEntity.ok("Imagen subida correctamente");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al subir la imagen");
        }
    }

}
