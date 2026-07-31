package cl.citamedica.sophic_cita_medica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.citamedica.sophic_cita_medica.model.CitaMedica;

@Repository
public interface CitaMedicaRepository extends JpaRepository <CitaMedica, Integer> {

}
