package ProyectoIntegradorCesde3.domain.repositories;

import ProyectoIntegradorCesde3.domain.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {


    Student save(Student student);

    Optional<Student> findById(Long id);

    List<Student> findAll();

    Student update(Student student);

    void deleteById(Long id);

    boolean existsById(Long id);


    boolean existsByEmail(String email);
}