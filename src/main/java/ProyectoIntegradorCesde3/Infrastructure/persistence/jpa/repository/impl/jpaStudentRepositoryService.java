package ProyectoIntegradorCesde3.Infrastructure.persistence.jpa.repository.impl;

import ProyectoIntegradorCesde3.Infrastructure.persistence.jpa.repository.jpaStudentRepository;
import ProyectoIntegradorCesde3.domain.model.Student;

import ProyectoIntegradorCesde3.domain.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public abstract class jpaStudentRepositoryService implements StudentRepository {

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
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }
}