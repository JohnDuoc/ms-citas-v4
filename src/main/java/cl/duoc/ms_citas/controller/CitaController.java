package cl.duoc.ms_citas.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ms_citas.dto.CitaRequestDTO;
import cl.duoc.ms_citas.dto.CitaResponseDTO;
import cl.duoc.ms_citas.service.CitaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/citas")

public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {

        this.citaService = citaService;
    }

    @GetMapping
    public ResponseEntity<List<CitaResponseDTO>> obtenerTodos() { // listar todas

        List<CitaResponseDTO> citas = citaService.obtenerTodos();
		citas.forEach(this::agregarLinks); // link hateohas
		return ResponseEntity.ok(citas);
        
    }

     @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) { // listar una en especifico

        CitaResponseDTO cita = citaService.obtnerPorId(id);

        if (cita == null) {
            return ResponseEntity.notFound().build();

        }
        agregarLinks(cita); // link hateohas
        return ResponseEntity.ok(cita);
    }

    @PostMapping
	public ResponseEntity<CitaResponseDTO> crearCita(@Valid @RequestBody CitaRequestDTO citaRequest) { // Crear una nueva cita

		CitaResponseDTO citaCreado = citaService.crearCita(citaRequest);
        agregarLinks(citaCreado);
		return ResponseEntity.status(HttpStatus.CREATED).body(citaCreado);
	}

    
    @PutMapping("/{id}")
	public ResponseEntity<?> cancelarCita(@PathVariable Integer id,
			@Valid @RequestBody CitaRequestDTO citaRequest) { // cancelar una cita especifica

		CitaResponseDTO citaCancelada = citaService.cancelarCita(id, citaRequest);

		if (citaCancelada == null) {

			return ResponseEntity.notFound().build();
		}
        agregarLinks(citaCancelada); // link hateohas
		return ResponseEntity.ok(citaCancelada);
	}

    // Buscar por fecha (después de)
	@GetMapping("/fecha")
	public ResponseEntity<List<CitaResponseDTO>>
			buscarPorFecha(@RequestParam String fechareserva)  {

		return ResponseEntity.ok(citaService.buscarPorFechareserva(fechareserva));
	}

    // Agrega los link  HATEOAS
    private void agregarLinks(CitaResponseDTO cita) {

		cita.add(linkTo(methodOn(CitaController.class).obtenerPorId(cita.getId())).withSelfRel());
		cita.add(linkTo(methodOn(CitaController.class).obtenerTodos()).withRel("citas"));
		cita.add(linkTo(methodOn(CitaController.class).cancelarCita(cita.getId(), null))
				.withRel("cancelar"));
		

	}

}
