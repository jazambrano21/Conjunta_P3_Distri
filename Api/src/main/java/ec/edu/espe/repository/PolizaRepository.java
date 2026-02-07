package ec.edu.espe.repository;

import ec.edu.espe.model.Poliza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PolizaRepository extends JpaRepository<Poliza, Long> {
    
    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);
    
    boolean existsByNumeroPoliza(String numeroPoliza);
    
    List<Poliza> findByClienteId(Long clienteId);
    
    List<Poliza> findByPlanSeguroId(Long planSeguroId);
    
    List<Poliza> findByEstado(Poliza.EstadoPoliza estado);
    
    List<Poliza> findByClienteIdAndEstado(Long clienteId, Poliza.EstadoPoliza estado);
    
    List<Poliza> findByFechaInicioBetween(LocalDate fechaInicio, LocalDate fechaFin);
    
    List<Poliza> findByClienteIdOrderByFechaInicioDesc(Long clienteId);
}
