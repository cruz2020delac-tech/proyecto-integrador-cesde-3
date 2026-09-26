package proyectointegradorcesde3.application.dto;

import jakarta.validation.constraints.NotNull;

public record CreateEnrollmentDto(
        @NotNull(message = "El ID del estudiante es obligatorio")
        Long studentId,

        @NotNull(message = "El ID del curso es obligatorio")
        Long courseId
) {
}