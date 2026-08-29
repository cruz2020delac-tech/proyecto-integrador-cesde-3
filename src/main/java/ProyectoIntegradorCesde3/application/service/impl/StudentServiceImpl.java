package ProyectoIntegradorCesde3.application.service.impl;

import ProyectoIntegradorCesde3.application.dto.StudentDTO;
import ProyectoIntegradorCesde3.application.mapper.StudentMapper;
import ProyectoIntegradorCesde3.application.service.StudentService;
import ProyectoIntegradorCesde3.domain.exception.StudentNotFoundException;
import ProyectoIntegradorCesde3.domain.model.Student;
import ProyectoIntegradorCesde3.domain.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentDTO create(StudentDTO studentDTO) {

        if (studentDTO.getFirstName() == null || studentDTO.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
        }
        if (studentDTO.getLastName() == null || studentDTO.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del estudiante es obligatorio");
        }
        if (studentDTO.getEmail() == null || !studentDTO.getEmail().contains("@")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }

        Student student = StudentMapper.toEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.toDTO(savedStudent);
    }

    @Override
    public StudentDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentMapper.toDTO(student);
    }

    @Override
    public List<StudentDTO> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO update(Long id, StudentDTO studentDTO) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        if (studentDTO.getFirstName() == null || studentDTO.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
        }
        if (studentDTO.getLastName() == null || studentDTO.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del estudiante es obligatorio");
        }
        if (studentDTO.getEmail() == null || !studentDTO.getEmail().contains("@")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }

        Student student = StudentMapper.toEntity(studentDTO);
        student.setId(id);
        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.toDTO(updatedStudent);
    }

    @Override
    public StudentDTO patch(Long id, StudentDTO studentDTO) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (studentDTO.getFirstName() != null && !studentDTO.getFirstName().trim().isEmpty()) {
            existingStudent.setFirstName(studentDTO.getFirstName());
        }
        if (studentDTO.getLastName() != null && !studentDTO.getLastName().trim().isEmpty()) {
            existingStudent.setLastName(studentDTO.getLastName());
        }
        if (studentDTO.getEmail() != null && studentDTO.getEmail().contains("@")) {
            existingStudent.setEmail(studentDTO.getEmail());
        }
        if (studentDTO.getBirthDate() != null) {
            existingStudent.setBirthDate(studentDTO.getBirthDate());
        }

        Student patchedStudent = studentRepository.save(existingStudent);
        return StudentMapper.toDTO(patchedStudent);
    }

    @Override
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}
