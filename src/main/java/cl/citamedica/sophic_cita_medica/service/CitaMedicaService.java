package cl.citamedica.sophic_cita_medica.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.citamedica.sophic_cita_medica.model.CitaMedica;
import cl.citamedica.sophic_cita_medica.repository.CitaMedicaRepository;

@Service
public class CitaMedicaService {

    @Autowired
    private CitaMedicaRepository citaMedicaRepo;

    // Metodo que lista todas las citas medicas
    public List <CitaMedica> listarTodasLasCitasMedicas(){
        return citaMedicaRepo.findAll();
    }

    // Metodo que guarda una cita medica
    public CitaMedica guardarUnaCitaMedica(CitaMedica nuevCitaMedica){
        return citaMedicaRepo.save(nuevCitaMedica);
    }

    // Metodo que busca una cita medica mediante el id
    public CitaMedica buscarCitaMedicaPorId(Integer id){
        return citaMedicaRepo.findById(id).orElse(null);
    }

    // Metodo que modifica una cita medica 
    //Funciona como metodo PUT (Distinto de PATCH ya que este actualiza todo, el PATCH actualiza algo en especifico)
    public CitaMedica modificarCitaMedica(CitaMedica citaMedicaModificada){
        return citaMedicaRepo.save(citaMedicaModificada);
    }

    // Metodo que elimina una cita medica mediante la busqueda de su id
    public void eliminarCitaMedica(Integer id){
        citaMedicaRepo.deleteById(id);
    }

}
