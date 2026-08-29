package ProyectoIntegradorCesde3.application.mapper;

import ProyectoIntegradorCesde3.application.dto.EnrollmentDTO;
import ProyectoIntegradorCesde3.domain.model.Enrollment;
import ProyectoIntegradorCesde3.domain.model.Student;

public class EnrollmentMapper {

    public EnrollmentMapper() {
    }

    public static EnrollmentDTO toDTO(Enrollment enrollment) {
        if (enrollment == null) return null;
        return new EnrollmentDTO(
                enrollment.getId(),
                enrollment.getStudent() != null ? enrollment.getStudent().getId() : null,
                enrollment.getCourse() != null ? enrollment.getCourse().getId() : null,
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()
        );
    }

    public static Enrollment toEntity(EnrollmentDTO dto) {
        if (dto == null) return null;

        Student student = new Student();
        student.setId(dto.getStudentId());

        return new Enrollment(
                student,
                dto.getId(),
                dto.getCourseId(),
                dto.getEnrollmentDate(),
                dto.getStatus()
        );
    }
}