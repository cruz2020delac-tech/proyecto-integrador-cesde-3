package ProyectoIntegradorCesde3.application.mapper;

import ProyectoIntegradorCesde3.application.dto.CourseDTO;
import ProyectoIntegradorCesde3.domain.model.Course;

public class CourseMapper {

    public static CourseDTO toDTO(Course course) {
        if (course == null) return null;
        return new CourseDTO(
                course.getId(),
                course.getCode(),
                course.getName(),
                course.getDescription(),
                course.getMaxCapacity()
        );
    }

    public static Course toEntity(CourseDTO dto) {
        if (dto == null) return null;
        return new Course(
                dto.getId(),
                dto.getCode(),
                dto.getName(),
                dto.getDescription(),
                dto.getMaxCapacity()
        );
    }
}