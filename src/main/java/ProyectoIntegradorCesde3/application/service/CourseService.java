package ProyectoIntegradorCesde3.application.service;

import ProyectoIntegradorCesde3.application.dto.CourseDTO;
import ProyectoIntegradorCesde3.domain.repositories.CourseRepository;
import ProyectoIntegradorCesde3.domain.repositories.StudentRepository;

import java.util.List;


public interface CourseService {

    CourseDTO create(CourseDTO courseDTO);

    CourseDTO findById(Long id);

    List<CourseDTO> findAll();

    CourseDTO update(Long id, CourseDTO courseDTO);

    void delete(Long id);
}