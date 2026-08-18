package ProyectoIntegradorCesde3.application.service;

import ProyectoIntegradorCesde3.application.dto.EnrollmentDTO;

import java.util.List;

public interface EnrollmentService {


    EnrollmentDTO create(EnrollmentDTO enrollmentDTO);

    EnrollmentDTO findById(Long id);

    List<EnrollmentDTO> findAll();

    EnrollmentDTO cancel(Long id);

    void delete(Long id);
}