package proyectointegradorcesde3.application.mapper;

import proyectointegradorcesde3.application.dto.EnrollmentDto;
import proyectointegradorcesde3.domain.model.Course;
import proyectointegradorcesde3.domain.model.Enrollment;
import proyectointegradorcesde3.domain.model.Student;

public class EnrollmentMapper {

    private EnrollmentMapper() {
    }

    public static EnrollmentDto toDTO(Enrollment enrollment) {
        if (enrollment == null) return null;
        return new EnrollmentDto(
                enrollment.getId(),
                enrollment.getStudent() != null ? enrollment.getStudent().getId() : null,
                enrollment.getCourse() != null ? enrollment.getCourse().getId() : null,
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()
        );
    }

    public static Enrollment toEntity(EnrollmentDto dto) {
        if (dto == null) return null;

        Student student = null;
        if (dto.getStudentId() != null) {
            student = new Student();
            student.setId(dto.getStudentId());
        }

        Course course = null;
        if (dto.getCourseId() != null) {
            course = new Course();
            course.setId(dto.getCourseId());
        }

        return new Enrollment(
                dto.getId(),
                student,
                course,
                dto.getEnrollmentDate(),
                dto.getStatus()
        );
    }
}