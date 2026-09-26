package proyectointegradorcesde3.application.service;

import proyectointegradorcesde3.application.dto.CourseDto;
import proyectointegradorcesde3.application.dto.CreateCourseDto;
import proyectointegradorcesde3.application.dto.UpdateCourseDto;

import java.util.List;

public interface CourseService {

    List<CourseDto> findAll();

    CourseDto findById(Long id);

    CourseDto create(CreateCourseDto courseDTO);

    CourseDto update(Long id, UpdateCourseDto courseDTO);

    CourseDto patch(Long id, UpdateCourseDto courseDTO);

    void delete(Long id);
}