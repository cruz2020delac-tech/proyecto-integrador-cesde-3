package proyectointegradorcesde3.Infrastructure.persistence;

import proyectointegradorcesde3.domain.model.Enrollment;
import proyectointegradorcesde3.domain.repositories.EnrollmentRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


public class InMemoryEnrollmentRepository implements EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    @Override
    public Enrollment save(Enrollment enrollment) {
        if (enrollment.getId() == null) {
            enrollment.setId(idSequence.getAndIncrement());
        }
        enrollments.add(enrollment);
        return enrollment;
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId() != null && e.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourse() != null && e.getCourse().getId().equals(courseId))
                .toList();
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        return enrollment;
    }

    @Override
    public void deleteById(Long id) {
        enrollments.removeIf(e -> e.getId() != null && e.getId().equals(id));
    }

    @Override
    public boolean existsById(Long id) {
        return enrollments.stream().anyMatch(e -> e.getId() != null && e.getId().equals(id));
    }

    @Override
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) {
        return enrollments.stream()
                .anyMatch(e -> e.getStudent() != null && e.getStudent().getId().equals(studentId)
                        && e.getCourse() != null && e.getCourse().getId().equals(courseId));
    }

    @Override
    public long countByCourseId(Long courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourse() != null && e.getCourse().getId().equals(courseId))
                .count();
    }
}