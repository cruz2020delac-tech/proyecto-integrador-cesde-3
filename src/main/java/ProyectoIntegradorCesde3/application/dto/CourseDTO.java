package ProyectoIntegradorCesde3.application.dto;

public class CourseDTO {


    private Long id;
    private String code;
    private String name;
    private String description;
    private Integer maxCapacity;


    public CourseDTO(Long id, String code, String name, String description, Integer maxCapacity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxCapacity = maxCapacity;
    }
}