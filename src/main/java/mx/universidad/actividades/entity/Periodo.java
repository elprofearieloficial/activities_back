package mx.universidad.actividades.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Periodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    // Getters y Setters

    private LocalDate fechaInicio;

    private LocalDate fechaTermino;
}
