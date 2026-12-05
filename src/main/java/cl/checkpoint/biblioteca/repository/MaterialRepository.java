package cl.checkpoint.biblioteca.repository;

import cl.checkpoint.biblioteca.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByDisponible(Boolean disponible);

    List<Material> findByTipoIgnoreCase(String tipo);
}
