package ec.edu.espe.service;

import ec.edu.espe.dto.PlanSeguroDTO;
import ec.edu.espe.model.PlanSeguro;
import ec.edu.espe.repository.PlanSeguroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlanSeguroService {
    
    @Autowired
    private PlanSeguroRepository planSeguroRepository;
    
    public List<PlanSeguroDTO> getAllPlanesSeguro() {
        return planSeguroRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PlanSeguroDTO getPlanSeguroById(Long id) {
        PlanSeguro planSeguro = planSeguroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PlanSeguro not found with id: " + id));
        return convertToDTO(planSeguro);
    }
    
    public PlanSeguroDTO getPlanSeguroByNombre(String nombre) {
        PlanSeguro planSeguro = planSeguroRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("PlanSeguro not found with nombre: " + nombre));
        return convertToDTO(planSeguro);
    }
    
    public List<PlanSeguroDTO> getPlanesSeguroByTipo(String tipo) {
        PlanSeguro.TipoSeguro tipoEnum = PlanSeguro.TipoSeguro.valueOf(tipo.toUpperCase());
        return planSeguroRepository.findByTipoOrderByNombre(tipoEnum).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PlanSeguroDTO createPlanSeguro(PlanSeguroDTO planSeguroDTO) {
        if (planSeguroRepository.existsByNombre(planSeguroDTO.getNombre())) {
            throw new RuntimeException("PlanSeguro already exists with nombre: " + planSeguroDTO.getNombre());
        }
        
        PlanSeguro planSeguro = convertToEntity(planSeguroDTO);
        PlanSeguro savedPlanSeguro = planSeguroRepository.save(planSeguro);
        return convertToDTO(savedPlanSeguro);
    }
    
    public PlanSeguroDTO updatePlanSeguro(Long id, PlanSeguroDTO planSeguroDTO) {
        PlanSeguro existingPlanSeguro = planSeguroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PlanSeguro not found with id: " + id));
        
        // Check if nombre is being changed and if new nombre already exists
        if (!existingPlanSeguro.getNombre().equals(planSeguroDTO.getNombre()) && 
            planSeguroRepository.existsByNombre(planSeguroDTO.getNombre())) {
            throw new RuntimeException("PlanSeguro already exists with nombre: " + planSeguroDTO.getNombre());
        }
        
        // Update fields
        existingPlanSeguro.setNombre(planSeguroDTO.getNombre());
        existingPlanSeguro.setTipo(PlanSeguro.TipoSeguro.valueOf(planSeguroDTO.getTipo().toUpperCase()));
        existingPlanSeguro.setPrimaBase(planSeguroDTO.getPrimaBase());
        existingPlanSeguro.setCoberturaMax(planSeguroDTO.getCoberturaMax());
        
        PlanSeguro updatedPlanSeguro = planSeguroRepository.save(existingPlanSeguro);
        return convertToDTO(updatedPlanSeguro);
    }
    
    public void deletePlanSeguro(Long id) {
        PlanSeguro planSeguro = planSeguroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PlanSeguro not found with id: " + id));
        planSeguroRepository.delete(planSeguro);
    }
    
    private PlanSeguroDTO convertToDTO(PlanSeguro planSeguro) {
        PlanSeguroDTO dto = new PlanSeguroDTO();
        dto.setId(planSeguro.getId());
        dto.setNombre(planSeguro.getNombre());
        dto.setTipo(planSeguro.getTipo().toString());
        dto.setPrimaBase(planSeguro.getPrimaBase());
        dto.setCoberturaMax(planSeguro.getCoberturaMax());
        dto.setCreatedAt(planSeguro.getCreatedAt());
        dto.setUpdatedAt(planSeguro.getUpdatedAt());
        return dto;
    }
    
    private PlanSeguro convertToEntity(PlanSeguroDTO dto) {
        PlanSeguro planSeguro = new PlanSeguro();
        planSeguro.setNombre(dto.getNombre());
        planSeguro.setTipo(PlanSeguro.TipoSeguro.valueOf(dto.getTipo().toUpperCase()));
        planSeguro.setPrimaBase(dto.getPrimaBase());
        planSeguro.setCoberturaMax(dto.getCoberturaMax());
        return planSeguro;
    }
}
