package cl.duoc.ms_citas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.ms_citas.dto.CitaRequestDTO;
import cl.duoc.ms_citas.dto.CitaResponseDTO;
import cl.duoc.ms_citas.entity.CitaEntity;
import cl.duoc.ms_citas.repository.CitaRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias - CitaService")

class CitaServiceTest {

    @Mock
    private CitaRepository citaRepository;

    @InjectMocks
    private CitaService citaService;

    private CitaEntity citaEntity;
    private CitaRequestDTO citaRequestDTO;

    @BeforeEach
    void setUp() {
        citaEntity = new CitaEntity();
        citaEntity.setId(1);
        citaEntity.setNombrepaciente("Abel Vargas");
        citaEntity.setNombremedico("GUSTAVO CHAVEZ");
        citaEntity.setFechareserva("04-05-2026");
        citaEntity.setCondicion("RESERVADA");
        citaEntity.setEstado(1);

        citaRequestDTO = new CitaRequestDTO();
        citaRequestDTO.setNombrepaciente("Abel Vargas");
        citaRequestDTO.setNombremedico("GUSTAVO CHAVEZ");
        citaRequestDTO.setFechareserva("04-05-2026");
    }

    @Test
    @DisplayName("Debería obtener todas las citas medicas") // Prueba 1
    void deberiaObtenerTodasLasCitas() {
        // Arrange
        CitaEntity cita2 = new CitaEntity();
        cita2.setId(2);
        cita2.setNombrepaciente("Guillermo Puentes");
        cita2.setNombremedico("CONSTANZA SEPULVEDA");
        cita2.setFechareserva("02-05-2026");
        cita2.setCondicion("RESERVADA");
        cita2.setEstado(1);

        when(citaRepository.findAll()).thenReturn(Arrays.asList(citaEntity, cita2));

        // Act
        List<CitaResponseDTO> resultado = citaService.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Abel Vargas", resultado.get(0).getNombrepaciente());
        assertEquals("Guillermo Puentes", resultado.get(1).getNombrepaciente());
        verify(citaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería retornar null cuando una cita no exista") // Prueba 2
    void deberiaRetornarNullCuandoCitaNoExiste() {
        // Arrange
        when(citaRepository.findById(anyInt())).thenReturn(Optional.empty());

        // Act
        CitaResponseDTO resultado = citaService.obtnerPorId(99);

        // Assert
        assertNull(resultado);
        verify(citaRepository, times(1)).findById(99);
    }

    @Test
    @DisplayName("Debería obtener una cita por ID cuando existe") // Prueba 3
    void deberiaObtenerCitaPorIdCuandoExiste() {
        // Arrange
        when(citaRepository.findById(1)).thenReturn(Optional.of(citaEntity));

        // Act
        CitaResponseDTO resultado = citaService.obtnerPorId(1);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Abel Vargas", resultado.getNombrepaciente());
        assertEquals("GUSTAVO CHAVEZ", resultado.getNombremedico());
        assertEquals("04-05-2026", resultado.getFechareserva());
        verify(citaRepository, times(1)).findById(1);
    }

	@Test
	@DisplayName("Debería crear una nueva cita")  // Prueba 4
	void deberiaCrearNuevaCita(){

		// Arrange
		when(citaRepository.save(any(CitaEntity.class))).thenReturn(citaEntity);

		// Act
		CitaResponseDTO resultado = citaService.crearCita(citaRequestDTO);

		// Assert
		assertNotNull(resultado);
		assertEquals("Abel Vargas", resultado.getNombrepaciente());
		assertEquals("GUSTAVO CHAVEZ", resultado.getNombremedico());
		assertEquals("04-05-2026", resultado.getFechareserva());
		verify(citaRepository, times(1)).save(any(CitaEntity.class));
	}

}
