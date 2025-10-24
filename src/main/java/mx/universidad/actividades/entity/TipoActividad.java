package mx.universidad.actividades.entity;


import jakarta.persistence.*;

@Entity
public class   TipoActividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    // Getters y Setters
}
