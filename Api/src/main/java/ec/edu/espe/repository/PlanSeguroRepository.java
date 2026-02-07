package ec.edu.espe.repository;

import ec.edu.espe.model.PlanSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanSeguroRepository extends JpaRepository<PlanSeguro, Long> {
    
    Optional<PlanSeguro> findByNombre(String nombre);
    
    boolean existsByNombre(String nombre);
    
    List<PlanSeguro> findByTipo(PlanSeguro.TipoSeguro tipo);
    
    List<PlanSeguro> findByTipoOrderByNombre(PlanSeguro.TipoSeguro tipo);
}
