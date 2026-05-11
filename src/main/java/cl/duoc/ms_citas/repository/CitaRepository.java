package cl.duoc.ms_citas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.ms_citas.entity.CitaEntity;

@Repository

public interface CitaRepository extends JpaRepository<CitaEntity, Integer> {

    // Usuarios creados después de cierta fecha
	List<CitaEntity> findByFechareserva(String fechareserva);

}
