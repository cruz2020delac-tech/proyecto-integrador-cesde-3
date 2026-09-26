package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import proyectointegradorcesde3.domain.model.Student;

import java.util.Optional;

@Repository
public interface jpaStudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
}