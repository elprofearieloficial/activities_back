package mx.universidad.profesores.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "trabajadores")
public class Profesor {

    @Id
    @Column(name = "Id_Tra", length = 5)
    private String id;

    @Column(name = "Id_Cam_FK", length = 10, nullable = false)
    private String idCamFk;

    @Column(name = "Nombre_Tra", length = 25)
    private String nombre;

    @Column(name = "Apellidop_Tra", length = 15)
    private String apellidoPaterno;

    @Column(name = "Apellidom_Tra", length = 15)
    private String apellidoMaterno;

    @Column(name = "Siglasgradomax_Tra", length = 8, nullable = false)
    private String siglasGradoMax;

    @Column(name = "Cargo_Tra", length = 40)
    private String cargo;
}

