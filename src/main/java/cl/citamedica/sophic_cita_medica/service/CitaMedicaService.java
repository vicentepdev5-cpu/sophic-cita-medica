package cl.citamedica.sophic_cita_medica.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.citamedica.sophic_cita_medica.client.ClienteClient;
import cl.citamedica.sophic_cita_medica.client.MedicoClient;
import cl.citamedica.sophic_cita_medica.client.PacienteClient;
import cl.citamedica.sophic_cita_medica.dto.BloqueHorarioDTO;
import cl.citamedica.sophic_cita_medica.dto.PacienteDTO;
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

//------------------------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    // Insetamos los 3 client para poder hacer llamados con el dto
    @Autowired
    private MedicoClient medicoClient;
    @Autowired
    private ClienteClient clienteClient;
    @Autowired
    private PacienteClient pacienteClient;

    // Metodo para que maneja llamadas entre los 3 ms (cliente, paciente y medico)
    public CitaMedica guardarUnaCitaMedicaConDTO(CitaMedica nuevaCitaMedica){

        // Variable para pasar temporalmente la validacion del header
        String rolFalso = "1";

    try{
        clienteClient.buscarClientePorId(rolFalso, nuevaCitaMedica.getCliente_id());
    } catch (Exception e){
        throw new RuntimeException("Error: El cliente (dueño) con ID" + nuevaCitaMedica.getCliente_id() + " no existe");
    }

    PacienteDTO pacienteEncontrado = null;
    try{
        pacienteEncontrado = pacienteClient.buscarPacientePorId(rolFalso, nuevaCitaMedica.getPaciente_id());

    } catch (Exception e){
        throw new RuntimeException("Error: el paciente con ID" + nuevaCitaMedica.getPaciente_id() + " no existe");
    }

    if (!pacienteEncontrado.getCliente_id().equals(nuevaCitaMedica.getCliente_id())){
        throw new RuntimeException("Error de seguriad: el paciente indicado no le pertenece a este cliente");
    }

        // Buscamos la lista de bloques de un medico en la fecha requerida
        List<BloqueHorarioDTO> bloquesDelMedico = medicoClient.obtenerBloquesDeUnMedico(
            rolFalso, 
            nuevaCitaMedica.getMedico_id(), 
            nuevaCitaMedica.getFecha().toString()
    );

        // Buscamos el bloque por su id y vemos si esta disponible
        // Variable para setearle el estado en caso de encontrarlo
        boolean bloqueDisponible = false;

        for (BloqueHorarioDTO bloque : bloquesDelMedico){
            if (bloque.getId().equals(nuevaCitaMedica.getBloqueId())){
                if (bloque.isDisponible()){
                    bloqueDisponible = true;
                    break; // Se encontro, se cambio el estado, por ende salimos del for
                }
            }
        }

        if (!bloqueDisponible){
            throw new RuntimeException("Error: El bloque horario no existe o ya ha sido reservado");
        }

        medicoClient.reservarBloquesDeHorario(rolFalso, nuevaCitaMedica.getBloqueId());

        nuevaCitaMedica.setEstadoCita("CITA AGENDADA");
        return citaMedicaRepo.save(nuevaCitaMedica);


    }


}
