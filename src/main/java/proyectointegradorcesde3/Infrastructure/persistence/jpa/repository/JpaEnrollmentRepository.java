package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import proyectointegradorcesde3.domain.model.Enrollment;

import java.util.List;

public interface JpaEnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByCourse_Id(Long courseId);
    boolean existsByStudent_IdAndCourse_Id(Long studentId, Long courseId);
    long countByCourse_Id(Long courseId);
}
