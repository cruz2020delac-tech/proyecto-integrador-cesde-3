package proyectointegradorcesde3.Infrastructure.persistence;

import proyectointegradorcesde3.domain.model.Student;
import proyectointegradorcesde3.domain.repositories.StudentRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository("inMemoryStudentRepository")
public class InMemoryStudentRepository implements StudentRepository {



    private final Map<Long, Student> database = new HashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    @Override
    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idSequence.getAndIncrement());
        }
        database.put(student.getId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public Student update(Student student) {
        database.put(student.getId(), student);
        return student;
    }

    @Override
    public void deleteById(Long id) {
        database.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return database.containsKey(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return database.values().stream()
                .anyMatch(student -> student.getEmail() != null && student.getEmail().equalsIgnoreCase(email));
    }
}