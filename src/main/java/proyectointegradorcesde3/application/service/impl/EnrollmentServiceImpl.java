package proyectointegradorcesde3.application.service.impl;

import proyectointegradorcesde3.application.dto.CreateEnrollmentDto;
import proyectointegradorcesde3.application.dto.EnrollmentDto;
import proyectointegradorcesde3.application.mapper.EnrollmentMapper;
import proyectointegradorcesde3.application.service.EnrollmentService;
import proyectointegradorcesde3.domain.exception.CourseNotFoundException;
import proyectointegradorcesde3.domain.exception.EnrollmentNotFoundException;
import proyectointegradorcesde3.domain.exception.StudentNotFoundException;
import proyectointegradorcesde3.domain.model.Course;
import proyectointegradorcesde3.domain.model.Enrollment;
import proyectointegradorcesde3.domain.model.EnrollmentStatus;
import proyectointegradorcesde3.domain.model.Student;
import proyectointegradorcesde3.domain.repositories.CourseRepository;
import proyectointegradorcesde3.domain.repositories.EnrollmentRepository;
import proyectointegradorcesde3.domain.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Qualifier;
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
                                 @Qualifier("jpaStudentRepositoryService") StudentRepository studentRepository,
                                 @Qualifier("jpaCourseRepositoryService") CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public EnrollmentDto create(CreateEnrollmentDto dto) {
        if (dto.studentId() == null) {
            throw new IllegalArgumentException("El ID del estudiante es obligatorio");
        }
        if (dto.courseId() == null) {
            throw new IllegalArgumentException("El ID del curso es obligatorio");
        }

        Student student = studentRepository.findById(dto.studentId())
                .orElseThrow(() -> new StudentNotFoundException(dto.studentId()));
        Course course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new CourseNotFoundException(dto.courseId()));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setStatus(EnrollmentStatus.ACTIVE);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.toDTO(savedEnrollment);
    }

    @Override
    public EnrollmentDto findById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
        return EnrollmentMapper.toDTO(enrollment);
    }

    @Override
    public List<EnrollmentDto> findAll() {
        return enrollmentRepository.findAll()
                .stream()
                .map(EnrollmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EnrollmentDto cancel(Long id) {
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