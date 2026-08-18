package ProyectoIntegradorCesde3.application.service.impl;


import ProyectoIntegradorCesde3.application.dto.CourseDTO;
import ProyectoIntegradorCesde3.application.mapper.CourseMapper;
import ProyectoIntegradorCesde3.application.service.CourseService;
import ProyectoIntegradorCesde3.domain.exception.CourseNotFoundException;
import ProyectoIntegradorCesde3.domain.model.Course;
import ProyectoIntegradorCesde3.domain.repositories.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDTO create(CourseDTO courseDTO) {

        if (courseDTO.getCode() == null || courseDTO.getCode().trim().isEmpty()) {
            throw new IllegalArgumentException("El código del curso es obligatorio");
        }
        if (courseDTO.getName() == null || courseDTO.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (courseDTO.getMaxCapacity() == null || courseDTO.getMaxCapacity() <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del curso debe ser mayor a 0");
        }


        Course course = CourseMapper.toEntity(courseDTO);
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.toDTO(savedCourse);
    }



    @Override
    public CourseDTO findById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
        return CourseMapper.toDTO(course);
    }

    @Override
    public List<CourseDTO> findAll() {
        return courseRepository.findAll()
                .stream()
                .map(CourseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CourseDTO update(Long id, CourseDTO courseDTO) {

        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }


        if (courseDTO.getCode() == null || courseDTO.getCode().trim().isEmpty()) {
            throw new IllegalArgumentException("El código del curso es obligatorio");
        }
        if (courseDTO.getName() == null || courseDTO.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (courseDTO.getMaxCapacity() == null || courseDTO.getMaxCapacity() <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del curso debe ser mayor a 0");
        }

        Course course = CourseMapper.toEntity(courseDTO);
        course.setId(id);
        Course updatedCourse = courseRepository.update(course);
        return CourseMapper.toDTO(updatedCourse);
    }

    @Override
    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }
        courseRepository.deleteById(id);
    }
}
