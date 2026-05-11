package cl.duoc.ms_citas.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)

public class CitaResponseDTO extends RepresentationModel<CitaResponseDTO> {
      
    private int id;
	private String nombrepaciente;
    private String nombremedico;	
	private String fechareserva;
	private String condicion;
    private int estado;


}
