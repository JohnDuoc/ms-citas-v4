package cl.duoc.ms_citas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.duoc.ms_citas.dto.CitaRequestDTO;
import cl.duoc.ms_citas.dto.CitaResponseDTO;
import cl.duoc.ms_citas.entity.CitaEntity;
import cl.duoc.ms_citas.repository.CitaRepository;

@Service

public class CitaService {
    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository) {

        this.citaRepository = citaRepository;
    }

    public List<CitaResponseDTO> obtenerTodos() {

        return citaRepository.findAll().stream().map(this::toDTO).toList();
    } 

    public CitaResponseDTO obtnerPorId(int id) {

        Optional<CitaEntity> cita = citaRepository.findById(id);
        return cita.map(this::toDTO).orElse(null);

    }

    private CitaResponseDTO toDTO(CitaEntity cita) {

        return new CitaResponseDTO(
        cita.getId(),
        cita.getNombrepaciente(),
        cita.getNombremedico(),
        cita.getFechareserva(),        
        cita.getCondicion(),
        cita.getEstado()
        
         );
    }

    public CitaResponseDTO crearCita(CitaRequestDTO citaRequest) {

        CitaEntity cita = new CitaEntity();

        cita.setCondicion(citaRequest.getCondicion());
        cita.setEstado(1);   
        cita.setFechareserva(citaRequest.getFechareserva());
        cita.setNombrepaciente(citaRequest.getNombrepaciente());
        cita.setNombremedico(citaRequest.getNombremedico());                              
                           
        CitaEntity citaGuardado = citaRepository.save(cita);
        return toDTO(citaGuardado);
    }

    public CitaResponseDTO cancelarCita(Integer id, CitaRequestDTO citaRequest) {

		Optional<CitaEntity> citaOptional = citaRepository.findById(id);

		if (citaOptional.isEmpty()) {

			return null;
		}

		CitaEntity cita = citaOptional.get();
		cita.setCondicion(citaRequest.getCondicion());
		cita.setEstado(2);
		cita.setFechareserva(citaRequest.getFechareserva());
        cita.setNombrepaciente(citaRequest.getNombrepaciente());
        cita.setNombremedico(citaRequest.getNombremedico());

		CitaEntity citaCancelada = citaRepository.save(cita);
		return toDTO(citaCancelada);
	}
    
    public List<CitaResponseDTO> buscarPorFechareserva(String fechareserva) {

		return citaRepository.findByFechareserva(fechareserva).stream().map(this::toDTO).toList();
	}
    
}
