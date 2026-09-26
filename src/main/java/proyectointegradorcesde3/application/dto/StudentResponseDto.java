package proyectointegradorcesde3.application.dto;

import java.time.LocalDate;

public record StudentResponseDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate
) {
}