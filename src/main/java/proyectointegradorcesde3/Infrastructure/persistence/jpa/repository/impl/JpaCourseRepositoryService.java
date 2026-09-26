package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.impl;

import proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.JpaCourseRepository;
import proyectointegradorcesde3.domain.model.Course;
import proyectointegradorcesde3.domain.repositories.CourseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("jpaCourseRepositoryService")
public class JpaCourseRepositoryService implements CourseRepository {

    private final JpaCourseRepository jpaRepository;

    public JpaCourseRepositoryService(JpaCourseRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Course save(Course course) {
        return jpaRepository.save(course);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Course update(Course course) {
        return jpaRepository.save(course);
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
    public boolean existsByCode(String code) {
        return jpaRepository.existsByCode(code);
    }
}