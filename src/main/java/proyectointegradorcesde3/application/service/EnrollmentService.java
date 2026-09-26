package proyectointegradorcesde3.application.service;

import proyectointegradorcesde3.application.dto.CreateEnrollmentDto;
import proyectointegradorcesde3.application.dto.EnrollmentDto;

import java.util.List;

public interface EnrollmentService {

    EnrollmentDto create(CreateEnrollmentDto createEnrollmentDto);

    EnrollmentDto findById(Long id);

    List<EnrollmentDto> findAll();

    EnrollmentDto cancel(Long id);

    void delete(Long id);
}