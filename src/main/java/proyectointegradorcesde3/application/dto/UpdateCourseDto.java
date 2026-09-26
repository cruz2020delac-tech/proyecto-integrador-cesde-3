package proyectointegradorcesde3.application.dto;

public record UpdateCourseDto(
        String code,
        String name,
        String description,
        Integer maxCapacity
) {
}