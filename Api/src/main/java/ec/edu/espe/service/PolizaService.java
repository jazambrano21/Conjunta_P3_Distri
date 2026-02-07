package ec.edu.espe.service;

import ec.edu.espe.dto.PolizaDTO;
import ec.edu.espe.model.Poliza;
import ec.edu.espe.repository.PolizaRepository;
import ec.edu.espe.repository.ClienteRepository;
import ec.edu.espe.repository.PlanSeguroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolizaService {
    
    @Autowired
    private PolizaRepository polizaRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired
    private PlanSeguroRepository planSeguroRepository;
    
    public List<PolizaDTO> getAllPolizas() {
        return polizaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PolizaDTO getPolizaById(Long id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza not found with id: " + id));
        return convertToDTO(poliza);
    }
    
    public PolizaDTO getPolizaByNumeroPoliza(String numeroPoliza) {
        Poliza poliza = polizaRepository.findByNumeroPoliza(numeroPoliza)
                .orElseThrow(() -> new RuntimeException("Poliza not found with número: " + numeroPoliza));
        return convertToDTO(poliza);
    }
    
    public List<PolizaDTO> getPolizasByClienteId(Long clienteId) {
        return polizaRepository.findByClienteIdOrderByFechaInicioDesc(clienteId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<PolizaDTO> getPolizasByPlanSeguroId(Long planSeguroId) {
        return polizaRepository.findByPlanSeguroId(planSeguroId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<PolizaDTO> getPolizasByEstado(String estado) {
        Poliza.EstadoPoliza estadoEnum = Poliza.EstadoPoliza.valueOf(estado.toUpperCase());
        return polizaRepository.findByEstado(estadoEnum).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<PolizaDTO> getPolizasActivasByCliente(Long clienteId) {
        return polizaRepository.findByClienteIdAndEstado(clienteId, Poliza.EstadoPoliza.ACTIVA).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PolizaDTO createPoliza(PolizaDTO polizaDTO) {
        if (polizaRepository.existsByNumeroPoliza(polizaDTO.getNumeroPoliza())) {
            throw new RuntimeException("Poliza already exists with número: " + polizaDTO.getNumeroPoliza());
        }
        
        Poliza poliza = convertToEntity(polizaDTO);
        Poliza savedPoliza = polizaRepository.save(poliza);
        return convertToDTO(savedPoliza);
    }
    
    public PolizaDTO updatePoliza(Long id, PolizaDTO polizaDTO) {
        Poliza existingPoliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza not found with id: " + id));
        
        // Check if numeroPoliza is being changed and if new numeroPoliza already exists
        if (!existingPoliza.getNumeroPoliza().equals(polizaDTO.getNumeroPoliza()) && 
            polizaRepository.existsByNumeroPoliza(polizaDTO.getNumeroPoliza())) {
            throw new RuntimeException("Poliza already exists with número: " + polizaDTO.getNumeroPoliza());
        }
        
        // Update fields
        existingPoliza.setNumeroPoliza(polizaDTO.getNumeroPoliza());
        existingPoliza.setFechaInicio(polizaDTO.getFechaInicio());
        existingPoliza.setFechaFin(polizaDTO.getFechaFin());
        existingPoliza.setPrimaMensual(polizaDTO.getPrimaMensual());
        existingPoliza.setEstado(Poliza.EstadoPoliza.valueOf(polizaDTO.getEstado().toUpperCase()));
        
        // Update relationships
        if (polizaDTO.getClienteId() != null) {
            existingPoliza.setCliente(clienteRepository.findById(polizaDTO.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente not found with id: " + polizaDTO.getClienteId())));
        }
        
        if (polizaDTO.getPlanSeguroId() != null) {
            existingPoliza.setPlanSeguro(planSeguroRepository.findById(polizaDTO.getPlanSeguroId())
                    .orElseThrow(() -> new RuntimeException("PlanSeguro not found with id: " + polizaDTO.getPlanSeguroId())));
        }
        
        Poliza updatedPoliza = polizaRepository.save(existingPoliza);
        return convertToDTO(updatedPoliza);
    }
    
    public void deletePoliza(Long id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza not found with id: " + id));
        polizaRepository.delete(poliza);
    }
    
    private PolizaDTO convertToDTO(Poliza poliza) {
        PolizaDTO dto = new PolizaDTO();
        dto.setId(poliza.getId());
        dto.setNumeroPoliza(poliza.getNumeroPoliza());
        dto.setFechaInicio(poliza.getFechaInicio());
        dto.setFechaFin(poliza.getFechaFin());
        dto.setPrimaMensual(poliza.getPrimaMensual());
        dto.setEstado(poliza.getEstado().toString());
        dto.setClienteId(poliza.getCliente().getId());
        dto.setClienteNombres(poliza.getCliente().getNombres());
        dto.setPlanSeguroId(poliza.getPlanSeguro().getId());
        dto.setPlanSeguroNombre(poliza.getPlanSeguro().getNombre());
        dto.setCreatedAt(poliza.getCreatedAt());
        dto.setUpdatedAt(poliza.getUpdatedAt());
        return dto;
    }
    
    private Poliza convertToEntity(PolizaDTO dto) {
        Poliza poliza = new Poliza();
        poliza.setNumeroPoliza(dto.getNumeroPoliza());
        poliza.setFechaInicio(dto.getFechaInicio());
        poliza.setFechaFin(dto.getFechaFin());
        poliza.setPrimaMensual(dto.getPrimaMensual());
        poliza.setEstado(Poliza.EstadoPoliza.valueOf(dto.getEstado().toUpperCase()));
        
        // Set relationships
        if (dto.getClienteId() != null) {
            poliza.setCliente(clienteRepository.findById(dto.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente not found with id: " + dto.getClienteId())));
        }
        
        if (dto.getPlanSeguroId() != null) {
            poliza.setPlanSeguro(planSeguroRepository.findById(dto.getPlanSeguroId())
                    .orElseThrow(() -> new RuntimeException("PlanSeguro not found with id: " + dto.getPlanSeguroId())));
        }
        
        return poliza;

    }
}
