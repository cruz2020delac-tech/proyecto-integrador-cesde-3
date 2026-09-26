package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.impl;

import proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.JpaEnrollmentRepository;
import proyectointegradorcesde3.domain.model.Enrollment;
import proyectointegradorcesde3.domain.repositories.EnrollmentRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaEnrollmentRepositoryService implements EnrollmentRepository {

    private final  JpaEnrollmentRepository jpaRepository;

    public JpaEnrollmentRepositoryService(JpaEnrollmentRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        return jpaRepository.save(enrollment);
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Enrollment> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return jpaRepository.findByCourse_Id(courseId);
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        return jpaRepository.save(enrollment);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) {
        return jpaRepository.existsByStudent_IdAndCourse_Id(studentId, courseId);
    }

    @Override
    public long countByCourseId(Long courseId) {
        return jpaRepository.countByCourse_Id(courseId);
    }
}
