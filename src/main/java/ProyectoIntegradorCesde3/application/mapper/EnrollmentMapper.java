package ProyectoIntegradorCesde3.application.mapper;

import ProyectoIntegradorCesde3.application.dto.EnrollmentDTO;
import ProyectoIntegradorCesde3.domain.model.Enrollment;

public class EnrollmentMapper {


    public static EnrollmentDTO toDTO(Enrollment enrollment) {
        if (enrollment == null) return null;
        return new EnrollmentDTO(
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()
        );
    }

    public static Enrollment toEntity(EnrollmentDTO dto) {
        if (dto == null) return null;
        return new Enrollment(
                dto.getId(),
                dto.getStudentId(),
                dto.getCourseId(),
                dto.getEnrollmentDate(),
                dto.getStatus()
        );
    }
}