package ec.edu.espe.repository;

import ec.edu.espe.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    Optional<Cliente> findByIdentificacion(String identificacion);
    
    boolean existsByIdentificacion(String identificacion);
    
    Optional<Cliente> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
