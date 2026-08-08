package ProyectoIntegradorCesde3.application.dto;

import java.time.LocalDate;

public class StudentDTO {


    public class StudentDto {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private LocalDate birthDate;

        public StudentDto() {
        }

        public StudentDto(Long id, String firstName, String lastName, String email, LocalDate birthDate) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.birthDate = birthDate;
        }


    }
}


