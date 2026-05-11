package cl.duoc.ms_citas.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "citas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaEntity {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false, length = 200)
	private String nombrepaciente;

	@Column(nullable = false, length = 255)
	private String nombremedico;

   	@Column(nullable = false)
	private String fechareserva;

    @Column(nullable = false, length = 100)
	private String condicion;

	@Column(nullable = false)
	private Integer estado;
    


}
