package mx.universidad.actividades.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;


@Data
@Entity
@Table(name = "actividades")
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;
    private LocalTime horaInicio;   // NUEVO
    private LocalTime horaTermino;  // NUEVO
    private int tipoActividad;
    private int cveResponsable;
    private String ubicacion;
    private String imagenUrl;


    // Getters y Setters
}


