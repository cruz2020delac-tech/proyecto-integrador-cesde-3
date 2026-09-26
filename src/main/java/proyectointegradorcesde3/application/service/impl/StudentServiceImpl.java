package proyectointegradorcesde3.application.service.impl;

import proyectointegradorcesde3.application.dto.CreateStudentDto;
import proyectointegradorcesde3.application.mapper.StudentMapper;
import proyectointegradorcesde3.application.service.StudentService;
import proyectointegradorcesde3.domain.exception.StudentNotFoundException;
import proyectointegradorcesde3.domain.model.Student;
import proyectointegradorcesde3.domain.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Qualifier; // <-- Agregado
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(@Qualifier("jpaStudentRepositoryService") StudentRepository studentRepository) { // <-- @Qualifier agregado
        this.studentRepository = studentRepository;
    }

    @Override
    public CreateStudentDto create(CreateStudentDto studentDTO) {
        validateStudentData(studentDTO);

        Student student = StudentMapper.toEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.toDTO(savedStudent);
    }

    @Override
    public CreateStudentDto findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentMapper.toDTO(student);
    }

    @Override
    public List<CreateStudentDto> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CreateStudentDto update(Long id, CreateStudentDto studentDTO) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        validateStudentData(studentDTO);

        Student student = StudentMapper.toEntity(studentDTO);
        student.setId(id);
        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.toDTO(updatedStudent);
    }

    @Override
    public CreateStudentDto patch(Long id, CreateStudentDto studentDTO) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (studentDTO.firstName() != null && !studentDTO.firstName().trim().isEmpty()) {
            existingStudent.setFirstName(studentDTO.firstName());
        }
        if (studentDTO.lastName() != null && !studentDTO.lastName().trim().isEmpty()) {
            existingStudent.setLastName(studentDTO.lastName());
        }
        if (studentDTO.email() != null && studentDTO.email().contains("@")) {
            existingStudent.setEmail(studentDTO.email());
        }
        if (studentDTO.phone() != null && !studentDTO.phone().trim().isEmpty()) {
            existingStudent.setPhone(studentDTO.phone());
        }
        if (studentDTO.birthDate() != null) {
            existingStudent.setBirthDate(studentDTO.birthDate());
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

    private void validateStudentData(CreateStudentDto dto) {
        if (dto.firstName() == null || dto.firstName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
        }
        if (dto.lastName() == null || dto.lastName().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del estudiante es obligatorio");
        }
        if (dto.email() == null || !dto.email().contains("@")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }
        if (dto.phone() == null || dto.phone().trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }
    }
}