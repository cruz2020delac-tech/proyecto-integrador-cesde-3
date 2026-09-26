package proyectointegradorcesde3.presentation.Advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import proyectointegradorcesde3.application.dto.response.ErrorResponse;
import proyectointegradorcesde3.domain.exception.ResourseAlreadyExistsException;
import proyectointegradorcesde3.domain.exception.ResourseConflictException;
import proyectointegradorcesde3.domain.exception.ResourseNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourseNotFoundException(ResourseNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "NOT_FOUND", ex.getMessage(), "/api"));
    }

    @ExceptionHandler(ResourseAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleResourceAlreadyExistsException(ResourseAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(409, "ALREADY_EXISTS", ex.getMessage(), "/api"));
    }

    @ExceptionHandler(ResourseConflictException.class)
    public ResponseEntity<ErrorResponse> handleResourceConflictException(ResourseConflictException ex) {
        String message = ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage();
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(409, "CONFLICT", message, "/api"));
    }
}