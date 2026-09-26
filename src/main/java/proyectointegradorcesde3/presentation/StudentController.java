package proyectointegradorcesde3.presentation;

import proyectointegradorcesde3.application.dto.CreateStudentDto;
import proyectointegradorcesde3.application.dto.response.ErrorResponse;
import proyectointegradorcesde3.application.service.StudentService;
import proyectointegradorcesde3.domain.exception.BusinessException;
import proyectointegradorcesde3.domain.exception.StudentNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        try {
            var students = studentService.findAll();
            return ResponseEntity.ok(students);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/students"));
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody CreateStudentDto createStudentDto) {
        try {
            var createdStudent = studentService.create(createStudentDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/students"));
        }
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Object> delete(@PathVariable Long studentId) {
        try {
            studentService.delete(studentId);
            return ResponseEntity.noContent().build();
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/students/" + studentId));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/students/" + studentId));
        }
    }
}