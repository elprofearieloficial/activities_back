package mx.universidad.actividades.entity;

import jakarta.persistence.*;

@Entity
public class Responsable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String cargo;

    private String correo;

    // Getters y Setters
}
