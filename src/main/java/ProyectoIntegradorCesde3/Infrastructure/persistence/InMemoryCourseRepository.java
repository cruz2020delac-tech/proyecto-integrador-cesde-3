
package ProyectoIntegradorCesde3.Infrastructure.persistence;

import ProyectoIntegradorCesde3.domain.model.Course;
import ProyectoIntegradorCesde3.domain.repositories.CourseRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
        import java.util.concurrent.atomic.AtomicLong;
        @Repository

public class InMemoryCourseRepository implements CourseRepository {

    private final Map<Long, Course> database = new HashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    @Override
    public Course save(Course course) {
        if (course.getId() == null) {
            course.setId(idSequence.getAndIncrement());
        }
        database.put(course.getId(), course);
        return course;
    }

    @Override
    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public Course update(Course course) {
        database.put(course.getId(), course);
        return course;
    }

    @Override
    public void deleteById(Long id) {
        database.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return database.containsKey(id);
    }
}