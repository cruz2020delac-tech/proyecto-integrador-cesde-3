package proyectointegradorcesde3.application.mapper;

import proyectointegradorcesde3.application.dto.CreateStudentDto;
import proyectointegradorcesde3.domain.model.Student;

public class StudentMapper {

    private StudentMapper() {
    }

    public static CreateStudentDto toDTO(Student student) {
        if (student == null) return null;
        return new CreateStudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getBirthDate()
        );
    }


    public static Student toEntity(CreateStudentDto dto) {
        if (dto == null) return null;
        return new Student(
                null,
                dto.firstName(),
                dto.lastName(),
                dto.email(),
                dto.phone(),
                dto.birthDate()
        );
    }
}