package ProyectoIntegradorCesde3.application.service;

import ProyectoIntegradorCesde3.application.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    List<StudentDTO> findAll();

    StudentDTO findById(Long id);

    StudentDTO create(StudentDTO studentDTO);

    StudentDTO update(Long id, StudentDTO studentDTO);

    StudentDTO patch(Long id, StudentDTO studentDTO);

    void delete(Long id);
}