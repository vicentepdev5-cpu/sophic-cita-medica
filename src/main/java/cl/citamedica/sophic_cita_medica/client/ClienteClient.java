package cl.citamedica.sophic_cita_medica.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import cl.citamedica.sophic_cita_medica.dto.ClienteDTO;

@FeignClient(name = "sophic-cliente", url = "http://localhost:8081")
public interface ClienteClient {

    // Metodo para buscar un cliente por su id
    @GetMapping("/clientes/{id}")
    ClienteDTO buscarClientePorId(
        @RequestHeader ("X-Rol-Empleado") String rol,
        @PathVariable("id") Integer id
    );

}
