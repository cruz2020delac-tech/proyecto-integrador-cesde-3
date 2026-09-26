package proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.impl;

import org.springframework.context.annotation.Primary; // <-- Agregado
import org.springframework.stereotype.Repository;
import proyectointegradorcesde3.Infrastructure.persistence.jpa.repository.jpaStudentRepository;
import proyectointegradorcesde3.domain.model.Student;
import proyectointegradorcesde3.domain.repositories.StudentRepository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary // <-- Agregado
public class jpaStudentRepositoryService implements StudentRepository {

    private final jpaStudentRepository studentRepository;

    public jpaStudentRepositoryService(jpaStudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student update(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
}