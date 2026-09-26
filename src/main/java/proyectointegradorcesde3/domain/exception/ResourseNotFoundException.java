package proyectointegradorcesde3.domain.exception;

public class ResourseNotFoundException extends BusinessException {

    public ResourseNotFoundException() {
        super();
    }

    public ResourseNotFoundException(String message) {
        super(message);
    }

    public ResourseNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}