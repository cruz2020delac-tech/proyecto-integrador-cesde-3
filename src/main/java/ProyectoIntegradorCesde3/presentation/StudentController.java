package ProyectoIntegradorCesde3.presentation;

import ProyectoIntegradorCesde3.application.dto.StudentDTO;
import ProyectoIntegradorCesde3.application.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDTO> list() {
        return studentService.findAll();
    }

    @PostMapping
    public StudentDTO create(@RequestBody StudentDTO studentDTO) {
        return studentService.create(studentDTO);
    }

    @DeleteMapping("/{studentId}")
    public void delete(@PathVariable Long studentId) {
        studentService.delete(studentId);
    }

    @GetMapping("/{studentId}")
    public StudentDTO getStudentByStudentId(@PathVariable Long studentId) {
        return studentService.findById(studentId);
    }

    @PutMapping("/{studentId}")
    public StudentDTO update(@PathVariable Long studentId, @RequestBody StudentDTO studentDTO) {
        return studentService.update(studentId, studentDTO);
    }

    @PatchMapping("/{studentId}")
    public StudentDTO patch(@PathVariable Long studentId, @RequestBody StudentDTO studentDTO) {
        return studentService.patch(studentId, studentDTO);
    }
}

