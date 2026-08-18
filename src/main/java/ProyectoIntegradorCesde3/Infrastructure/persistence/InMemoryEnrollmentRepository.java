package ProyectoIntegradorCesde3.Infrastructure.persistence;

import ProyectoIntegradorCesde3.domain.model.Enrollment;
import ProyectoIntegradorCesde3.domain.repositories.EnrollmentRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Repository

public class InMemoryEnrollmentRepository implements EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    @Override
    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .toList();
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        return enrollment;
    }

    @Override
    public void deleteById(Long id) {
        enrollments.removeIf(e -> e.getId().equals(id));
    }

    @Override
    public boolean existsById(Long id) {
        return enrollments.stream().anyMatch(e -> e.getId().equals(id));
    }

    @Override
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) {
        return enrollments.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId));
    }

    @Override
    public long countByCourseId(Long courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .count();
    }
}