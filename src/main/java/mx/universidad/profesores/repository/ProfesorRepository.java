package mx.universidad.profesores.repository;


import mx.universidad.profesores.entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, String> {
    // Puedes agregar métodos personalizados si lo necesitas
}

