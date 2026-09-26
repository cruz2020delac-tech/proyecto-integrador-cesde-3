
package proyectointegradorcesde3.application.dto;

import java.time.LocalDate;

public record UpdateStudentDto(
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate
) {
}