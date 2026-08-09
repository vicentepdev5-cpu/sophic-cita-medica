package cl.citamedica.sophic_cita_medica.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import cl.citamedica.sophic_cita_medica.dto.BloqueHorarioDTO;

@FeignClient(name = "sophic-medico", url = "http://localhost:8082") // Se coloca la url del ms de donde se recibira la info, en este caso ms de medico (8082)
public interface MedicoClient {


    // Metodo para consultar los bloques de horario disponibles de un medico
    @GetMapping("/bloquesdehorarios")
    List<BloqueHorarioDTO> obtenerBloquesDeUnMedico(
            @RequestHeader ("X-Rol-Empleado") String rol,
            @RequestParam ("medicoId") Integer medicoId,
            @RequestParam ("fecha") String fecha
    );

    @PutMapping("/bloquesdehorarios/reservar/{id}")
    void reservarBloquesDeHorario(
            @RequestHeader("X-Rol-Empleado") String rol,
            @PathVariable("id") Integer id
    );
    
}
