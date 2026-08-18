package ProyectoIntegradorCesde3.application.mapper;

import ProyectoIntegradorCesde3.application.dto.StudentDTO;
import ProyectoIntegradorCesde3.domain.model.Student;

public class StudentMapper {


    public static StudentDTO toDTO(Student student) {
        if (student == null) return null;
        return new StudentDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getBirthDate()
        );
    }

    public static Student toEntity(StudentDTO dto) {
        if (dto == null) return null;
        return new Student(
                dto.getId(),
                dto.getFirstName(),
                dto.getLastName(),
                dto.getEmail(),
                dto.getBirthDate()
        );
    }
}