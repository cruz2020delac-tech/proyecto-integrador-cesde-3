package proyectointegradorcesde3.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCourseDto(
        Long id,
        @NotBlank
        String code,
        @NotBlank
        String name,
        String description,
        @NotNull
        Integer maxCapacity
) {
}