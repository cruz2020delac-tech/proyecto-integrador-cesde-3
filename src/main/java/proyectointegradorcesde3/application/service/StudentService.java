package proyectointegradorcesde3.application.service;

import proyectointegradorcesde3.application.dto.CreateStudentDto;

import java.util.List;

public interface StudentService {

    List<CreateStudentDto> findAll();

    CreateStudentDto findById(Long id);

    CreateStudentDto create(CreateStudentDto studentDTO);

    CreateStudentDto update(Long id, CreateStudentDto studentDTO);

    CreateStudentDto patch(Long id, CreateStudentDto studentDTO);

    void delete(Long id);
}