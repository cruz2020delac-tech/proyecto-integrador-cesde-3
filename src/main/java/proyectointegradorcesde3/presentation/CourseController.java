package proyectointegradorcesde3.presentation;

import proyectointegradorcesde3.application.dto.CreateCourseDto;
import proyectointegradorcesde3.application.dto.UpdateCourseDto;
import proyectointegradorcesde3.application.dto.response.ErrorResponse;
import proyectointegradorcesde3.application.service.CourseService;
import proyectointegradorcesde3.domain.exception.BusinessException;
import proyectointegradorcesde3.domain.exception.CourseNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        try {
            var courses = courseService.findAll();
            return ResponseEntity.ok(courses);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/courses"));
        }
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<Object> findById(@PathVariable Long courseId) {
        try {
            var course = courseService.findById(courseId);
            return ResponseEntity.ok(course);
        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/courses/" + courseId));
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody CreateCourseDto courseDto) {
        try {
            var createdCourse = courseService.create(courseDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/courses"));
        }
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<Object> update(@PathVariable Long courseId, @RequestBody UpdateCourseDto courseDto) {
        try {
            var updatedCourse = courseService.update(courseId, courseDto);
            return ResponseEntity.ok(updatedCourse);
        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/courses/" + courseId));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/courses/" + courseId));
        }
    }

    @PatchMapping("/{courseId}")
    public ResponseEntity<Object> patch(@PathVariable Long courseId, @RequestBody UpdateCourseDto courseDto) {
        try {
            var patchedCourse = courseService.patch(courseId, courseDto);
            return ResponseEntity.ok(patchedCourse);
        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/courses/" + courseId));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/courses/" + courseId));
        }
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<Object> delete(@PathVariable Long courseId) {
        try {
            courseService.delete(courseId);
            return ResponseEntity.noContent().build();
        } catch (CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "NOT_FOUND", e.getMessage(), "/api/courses/" + courseId));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(400, "BAD_REQUEST", e.getMessage(), "/api/courses/" + courseId));
        }
    }
}