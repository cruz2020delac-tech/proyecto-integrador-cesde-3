package proyectointegradorcesde3.domain.repositories;

import proyectointegradorcesde3.domain.model.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {

    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findById(Long id);

    List<Enrollment> findAll();

    List<Enrollment> findByCourseId(Long courseId);

    Enrollment update(Enrollment enrollment);

    void deleteById(Long id);

    boolean existsById(Long id);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    long countByCourseId(Long courseId);
}