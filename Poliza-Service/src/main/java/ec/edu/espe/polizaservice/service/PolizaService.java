package ec.edu.espe.polizaservice.service;

import ec.edu.espe.polizaservice.dto.PolizaDTO;
import ec.edu.espe.polizaservice.model.Poliza;
import ec.edu.espe.polizaservice.repository.PolizaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolizaService {
    
    @Autowired
    private PolizaRepository polizaRepository;
    
    public List<PolizaDTO> getAllPolizas() {
        return polizaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PolizaDTO getPolizaById(Long id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada con id: " + id));
        return convertToDTO(poliza);
    }
    
    public PolizaDTO getPolizaByNumero(String numeroPoliza) {
        Poliza poliza = polizaRepository.findByNumeroPoliza(numeroPoliza)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada con número: " + numeroPoliza));
        return convertToDTO(poliza);
    }
    
    public List<PolizaDTO> getPolizasByClienteId(Long clienteId) {
        return polizaRepository.findByClienteId(clienteId).stream()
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
    
    public List<PolizaDTO> getPolizasPorRangoPrima(Double min, Double max) {
        return polizaRepository.findByPrimaMensualBetween(min, max).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PolizaDTO createPoliza(PolizaDTO polizaDTO) {
        if (polizaRepository.existsByNumeroPoliza(polizaDTO.getNumeroPoliza())) {
            throw new RuntimeException("Ya existe una póliza con el número: " + polizaDTO.getNumeroPoliza());
        }
        
        Poliza poliza = convertToEntity(polizaDTO);
        Poliza savedPoliza = polizaRepository.save(poliza);
        return convertToDTO(savedPoliza);
    }
    
    public PolizaDTO updatePoliza(Long id, PolizaDTO polizaDTO) {
        Poliza existingPoliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada con id: " + id));
        
        // Check if numeroPoliza is being changed and if new numero already exists
        if (!existingPoliza.getNumeroPoliza().equals(polizaDTO.getNumeroPoliza()) && 
            polizaRepository.existsByNumeroPoliza(polizaDTO.getNumeroPoliza())) {
            throw new RuntimeException("Ya existe una póliza con el número: " + polizaDTO.getNumeroPoliza());
        }
        
        // Update fields
        existingPoliza.setNumeroPoliza(polizaDTO.getNumeroPoliza());
        existingPoliza.setFechaInicio(polizaDTO.getFechaInicio());
        existingPoliza.setFechaFin(polizaDTO.getFechaFin());
        existingPoliza.setPrimaMensual(polizaDTO.getPrimaMensual());
        existingPoliza.setEstado(Poliza.EstadoPoliza.valueOf(polizaDTO.getEstado().toUpperCase()));
        existingPoliza.setClienteId(polizaDTO.getClienteId());
        existingPoliza.setPlanSeguroId(polizaDTO.getPlanSeguroId());
        
        Poliza updatedPoliza = polizaRepository.save(existingPoliza);
        return convertToDTO(updatedPoliza);
    }
    
    public void deletePoliza(Long id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada con id: " + id));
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
        dto.setClienteId(poliza.getClienteId());
        dto.setPlanSeguroId(poliza.getPlanSeguroId());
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
        poliza.setClienteId(dto.getClienteId());
        poliza.setPlanSeguroId(dto.getPlanSeguroId());
        return poliza;
    }
}
