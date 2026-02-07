package ec.edu.espe.polizaservice.repository;

import ec.edu.espe.polizaservice.model.Poliza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    
    @Query("SELECT p FROM Poliza p WHERE p.fechaInicio BETWEEN :inicio AND :fin")
    List<Poliza> findByFechaInicioBetween(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);
    
    @Query("SELECT p FROM Poliza p WHERE p.fechaFin BETWEEN :inicio AND :fin")
    List<Poliza> findByFechaFinBetween(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);
    
    @Query("SELECT p FROM Poliza p WHERE p.primaMensual BETWEEN :min AND :max")
    List<Poliza> findByPrimaMensualBetween(@Param("min") Double min, @Param("max") Double max);
}
