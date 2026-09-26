package proyectointegradorcesde3.application.service.impl;

import proyectointegradorcesde3.application.dto.CourseDto;
import proyectointegradorcesde3.application.dto.CreateCourseDto;
import proyectointegradorcesde3.application.dto.UpdateCourseDto;
import proyectointegradorcesde3.application.mapper.CourseMapper;
import proyectointegradorcesde3.application.service.CourseService;
import proyectointegradorcesde3.domain.exception.CourseNotFoundException;
import proyectointegradorcesde3.domain.model.Course;
import proyectointegradorcesde3.domain.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(@Qualifier("jpaCourseRepositoryService") CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDto create(CreateCourseDto courseDTO) {
        validateCreateCourseData(courseDTO);

        Course course = CourseMapper.toEntity(courseDTO);
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.toDTO(savedCourse);
    }

    @Override
    public CourseDto findById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
        return CourseMapper.toDTO(course);
    }

    @Override
    public List<CourseDto> findAll() {
        return courseRepository.findAll()
                .stream()
                .map(CourseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CourseDto update(Long id, UpdateCourseDto courseDTO) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
        validateUpdateCourseData(courseDTO);

        CourseMapper.updateEntityFromDto(existingCourse, courseDTO);
        Course updatedCourse = courseRepository.save(existingCourse);
        return CourseMapper.toDTO(updatedCourse);
    }

    @Override
    public CourseDto patch(Long id, UpdateCourseDto courseDTO) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        CourseMapper.patchEntityFromDto(existingCourse, courseDTO);

        Course patchedCourse = courseRepository.save(existingCourse);
        return CourseMapper.toDTO(patchedCourse);
    }

    @Override
    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }
        courseRepository.deleteById(id);
    }

    private void validateCreateCourseData(CreateCourseDto dto) {
        if (dto.code() == null || dto.code().trim().isEmpty()) {
            throw new IllegalArgumentException("El código del curso es obligatorio");
        }
        if (dto.name() == null || dto.name().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (dto.maxCapacity() == null || dto.maxCapacity() <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del curso debe ser mayor a 0");
        }
    }

    private void validateUpdateCourseData(UpdateCourseDto dto) {
        if (dto.code() == null || dto.code().trim().isEmpty()) {
            throw new IllegalArgumentException("El código del curso es obligatorio");
        }
        if (dto.name() == null || dto.name().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (dto.maxCapacity() == null || dto.maxCapacity() <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del curso debe ser mayor a 0");
        }
    }
}