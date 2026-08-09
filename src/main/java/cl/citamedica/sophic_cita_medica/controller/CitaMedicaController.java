package cl.citamedica.sophic_cita_medica.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import cl.citamedica.sophic_cita_medica.model.CitaMedica;
import cl.citamedica.sophic_cita_medica.service.CitaMedicaService;


@RestController
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService citaMedicaSer;

    @GetMapping("/citasMedicas")
    @ResponseBody
    public ResponseEntity <List<CitaMedica>> retornarTodasLasCitasMedicas(@RequestHeader ("X-Rol-Empleado") String rol){
        if(!rol.equals("1") && !rol.equals("2")){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); //Retorna codigo 403 por falta de permisos
        }

        try{
            List <CitaMedica> citasMedicas = citaMedicaSer.listarTodasLasCitasMedicas();
            return ResponseEntity.ok(citasMedicas); //Retorna codigo 200 que significa que salio todo bien

        }catch (Exception e){
            return ResponseEntity.internalServerError().build(); //Retorna codigo 500 si falla la petición
        }
        
    }

    // Se modifico el metodo segun la nueva regla de negocio del DTO
    // Se cambio el ResponseEntity <CitaMedica> por <?> que significa que la respuesta puede ser flexible: si sale bien devuelve la cita, sino, 1 string con el mensaje
    @PostMapping("/citasMedicas")
    @ResponseBody
    public ResponseEntity <?> crearUnaCitaMedica(@RequestHeader ("X-Rol-Empleado") String rol, @RequestBody CitaMedica nuevaCitaMedica){
        if(!rol.equals("1") && !rol.equals("2")){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); //Retorna codigo 403 por falta de permisos
        }

        try{
            CitaMedica citaMedicaGuardada = citaMedicaSer.guardarUnaCitaMedicaConDTO(nuevaCitaMedica);
            return ResponseEntity.ok(citaMedicaGuardada); //Retorna codigo 200 que significa que salio todo bien
            
        }catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());

        }catch (Exception e){
            return ResponseEntity.internalServerError().build(); //Retorna codigo 500 si falla la petición
        }
    }

    @PutMapping("/citasMedicas/{id}")
    @ResponseBody
    public ResponseEntity <CitaMedica> retornaCitaMedicaModificadaPorSuId(@RequestHeader ("X-Rol-Empleado") String rol, @RequestBody CitaMedica citaMedicaModificada, @PathVariable Integer id){
        if (!rol.equals("1") && !rol.equals("2")){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); //Retorna codigo 403 por falta de permisos
        }
        
        try{
            citaMedicaModificada.setId(id);
            CitaMedica citaMedicaCambiada = citaMedicaSer.modificarCitaMedica(citaMedicaModificada);
            return ResponseEntity.ok(citaMedicaCambiada); //Retorna codigo 200 que significa que salio todo bien

        }catch (Exception e){
            return ResponseEntity.internalServerError().build(); //Retorna codigo 500 si falla la petición
        }
        
    }

    @DeleteMapping("/citasMedicas/{id}")
    public ResponseEntity <Void> eliminarUnaCitaMedicaMedianteElId(@RequestHeader ("X-Rol-Empleado") String rol, @PathVariable Integer id){
        if (!rol.equals("1") && !rol.equals("2")){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); //Retorna codigo 403 por falta de permisos
        }

        try{
            citaMedicaSer.eliminarCitaMedica(id);
            return ResponseEntity.ok().build(); //Retorna codigo 200 que significa que salio todo bien

        }catch (Exception e){
            return ResponseEntity.internalServerError().build(); //Retorna codigo 500 si falla la petición
        }
    }

}
