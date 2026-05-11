package cl.duoc.ms_citas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CitaRequestDTO {

     @NotBlank(message = "El nombre del paciente es obligatorio")
	private String nombrepaciente;

	@NotBlank(message = "El nombre del medico es obligatorio")
	private String nombremedico;

	@NotBlank(message = "La fecha es obligatoria")
	@Pattern(regexp = "^\\d{2}-\\d{2}-\\d{2}$", message = "La fecha debe tener formato dd-MM-yy")
	private String fechareserva;

	@NotBlank(message = "La condición de la cita es obligatoria")
	private String condicion;


}
