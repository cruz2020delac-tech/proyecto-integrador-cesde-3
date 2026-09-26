package proyectointegradorcesde3.presentation;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proyectointegradorcesde3.application.dto.CreateEnrollmentDto;
import proyectointegradorcesde3.application.dto.response.ErrorResponse;
import proyectointegradorcesde3.application.service.EnrollmentService;
import proyectointegradorcesde3.domain.exception.BusinessException;
import proyectointegradorcesde3.domain.exception.EnrollmentNotFoundException;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "http://localhost:5173")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        try {
            var enrollments = enrollmentService.findAll();
            return ResponseEntity.ok(enrollments);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/enrollments"));
        }
    }

    @GetMapping("/{enrollmentId}")
    public ResponseEntity<Object> findById(@PathVariable Long enrollmentId) {
        try {
            var enrollment = enrollmentService.findById(enrollmentId);
            return ResponseEntity.ok(enrollment);
        } catch (EnrollmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/enrollments/" + enrollmentId));
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody CreateEnrollmentDto createEnrollmentDto) {
        try {
            var createdEnrollment = enrollmentService.create(createEnrollmentDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEnrollment);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/enrollments"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/enrollments"));
        }
    }

    @PatchMapping("/{enrollmentId}/cancel")
    public ResponseEntity<Object> cancel(@PathVariable Long enrollmentId) {
        try {
            var cancelledEnrollment = enrollmentService.cancel(enrollmentId);
            return ResponseEntity.ok(cancelledEnrollment);
        } catch (EnrollmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/enrollments/" + enrollmentId));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ErrorResponse(409, "CONFLICT", e.getMessage(), "/api/enrollments/" + enrollmentId));
        }
    }

    @DeleteMapping("/{enrollmentId}")
    public ResponseEntity<Object> delete(@PathVariable Long enrollmentId) {
        try {
            enrollmentService.delete(enrollmentId);
            return ResponseEntity.noContent().build();
        } catch (EnrollmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/enrollments/" + enrollmentId));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/enrollments/" + enrollmentId));
        }
    }
}