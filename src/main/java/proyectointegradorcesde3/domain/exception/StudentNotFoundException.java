package proyectointegradorcesde3.domain.exception;

public class StudentNotFoundException extends ResourseNotFoundException {
    public StudentNotFoundException(Long id) {
        super("Student not found: " + id);
    }
}