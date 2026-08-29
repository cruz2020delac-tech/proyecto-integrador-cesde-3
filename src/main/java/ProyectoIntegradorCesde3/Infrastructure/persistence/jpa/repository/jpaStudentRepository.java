package ProyectoIntegradorCesde3.Infrastructure.persistence.jpa.repository;

import ProyectoIntegradorCesde3.domain.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface jpaStudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
}