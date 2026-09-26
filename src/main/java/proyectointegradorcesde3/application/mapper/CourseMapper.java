package proyectointegradorcesde3.application.mapper;

import proyectointegradorcesde3.application.dto.CourseDto;
import proyectointegradorcesde3.application.dto.CreateCourseDto;
import proyectointegradorcesde3.application.dto.UpdateCourseDto;
import proyectointegradorcesde3.domain.model.Course;

public class CourseMapper {

    private CourseMapper() {
    }

    public static CourseDto toDTO(Course course) {
        if (course == null) return null;
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setCode(course.getCode());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setMaxCapacity(course.getMaxCapacity());
        return dto;
    }

    public static Course toEntity(CourseDto dto) {
        if (dto == null) return null;
        Course course = new Course();
        course.setId(dto.getId());
        course.setCode(dto.getCode());
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setMaxCapacity(dto.getMaxCapacity());
        return course;
    }

    public static Course toEntity(CreateCourseDto dto) {
        if (dto == null) return null;
        Course course = new Course();
        course.setId(dto.id());
        course.setCode(dto.code());
        course.setName(dto.name());
        course.setDescription(dto.description());
        course.setMaxCapacity(dto.maxCapacity());
        return course;
    }

    public static void updateEntityFromDto(Course course, UpdateCourseDto dto) {
        if (dto == null || course == null) return;
        course.setCode(dto.code());
        course.setName(dto.name());
        course.setDescription(dto.description());
        course.setMaxCapacity(dto.maxCapacity());
    }

    public static void patchEntityFromDto(Course course, UpdateCourseDto dto) {
        if (dto == null || course == null) return;
        if (dto.code() != null && !dto.code().trim().isEmpty()) {
            course.setCode(dto.code());
        }
        if (dto.name() != null && !dto.name().trim().isEmpty()) {
            course.setName(dto.name());
        }
        if (dto.description() != null) {
            course.setDescription(dto.description());
        }
        if (dto.maxCapacity() != null && dto.maxCapacity() > 0) {
            course.setMaxCapacity(dto.maxCapacity());
        }
    }
}