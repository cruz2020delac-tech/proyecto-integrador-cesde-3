package ProyectoIntegradorCesde3.application.service.impl;

import ProyectoIntegradorCesde3.application.dto.EnrollmentDTO;
import ProyectoIntegradorCesde3.application.mapper.EnrollmentMapper;
import ProyectoIntegradorCesde3.application.service.EnrollmentService;
import ProyectoIntegradorCesde3.domain.exception.CourseNotFoundException;
import ProyectoIntegradorCesde3.domain.exception.EnrollmentNotFoundException;
import ProyectoIntegradorCesde3.domain.exception.StudentNotFoundException;
import ProyectoIntegradorCesde3.domain.model.Enrollment;
import ProyectoIntegradorCesde3.domain.model.EnrollmentStatus;
import ProyectoIntegradorCesde3.domain.repositories.CourseRepository;
import ProyectoIntegradorCesde3.domain.repositories.EnrollmentRepository;
import ProyectoIntegradorCesde3.domain.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,
                                 StudentRepository studentRepository,
                                 CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public EnrollmentDTO create(EnrollmentDTO dto) {

        if (dto.getStudentId() == null) {
            throw new IllegalArgumentException("El ID del estudiante es obligatorio");
        }
        if (dto.getCourseId() == null) {
            throw new IllegalArgumentException("El ID del curso es obligatorio");
        }


        if (!studentRepository.existsById(dto.getStudentId())) {
            throw new StudentNotFoundException(dto.getStudentId());
        }
        if (!courseRepository.existsById(dto.getCourseId())) {
            throw new CourseNotFoundException(dto.getCourseId());
        }



        Enrollment enrollment = EnrollmentMapper.toEntity(dto);
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setStatus(EnrollmentStatus.ACTIVE);


        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.toDTO(savedEnrollment);
    }

    @Override
    public EnrollmentDTO findById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
        return EnrollmentMapper.toDTO(enrollment);
    }

    @Override
    public List<EnrollmentDTO> findAll() {
        return enrollmentRepository.findAll()
                .stream()
                .map(EnrollmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EnrollmentDTO cancel(Long id) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));

        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {
            throw new IllegalStateException("La matrícula con ID " + id + " ya se encuentra cancelada.");
        }


        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        Enrollment updatedEnrollment = enrollmentRepository.update(enrollment);


        return EnrollmentMapper.toDTO(updatedEnrollment);
    }

    @Override
    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new EnrollmentNotFoundException(id);
        }
        enrollmentRepository.deleteById(id);
    }
}