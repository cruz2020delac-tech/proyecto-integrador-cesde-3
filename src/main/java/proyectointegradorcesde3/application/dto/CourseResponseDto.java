package proyectointegradorcesde3.application.dto;

public record CourseResponseDto(
        Long id,
        String code,
        String name,
        String description,
        Integer maxCapacity
) {
}