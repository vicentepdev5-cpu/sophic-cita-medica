package cl.citamedica.sophic_cita_medica.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import cl.citamedica.sophic_cita_medica.dto.PacienteDTO;

@FeignClient(name = "sophic-paciente", url = "http://localhost:8083")
public interface PacienteClient {

    @GetMapping("/pacientes/{id}")
    PacienteDTO buscarPacientePorId(
        @RequestHeader ("X-Rol-Empleado") String rol,
        @PathVariable("id") Integer id
    );

}
