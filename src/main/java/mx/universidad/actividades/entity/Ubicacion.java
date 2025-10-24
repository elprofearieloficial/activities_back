package mx.universidad.actividades.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity

public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String direccion;

    // Getters y Setters
}
