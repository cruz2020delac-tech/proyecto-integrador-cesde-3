package ProyectoIntegradorCesde3.application.dto;

import ProyectoIntegradorCesde3.domain.model.EnrollmentStatus;

import java.time.LocalDate;

public class EnrollmentDTO {


    private Long id;
    private Long studentId;
    private Long courseId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus status;

    public EnrollmentDTO() {}

    public EnrollmentDTO(Long id, Long studentId, Long courseId, LocalDate enrollmentDate, EnrollmentStatus status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }
}