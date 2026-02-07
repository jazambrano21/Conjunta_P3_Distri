package ec.edu.espe.controller;

import ec.edu.espe.dto.PlanSeguroDTO;
import ec.edu.espe.service.PlanSeguroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planes-seguro")
@CrossOrigin(origins = "*")
public class PlanSeguroController {
    
    @Autowired
    private PlanSeguroService planSeguroService;
    
    @GetMapping
    public ResponseEntity<List<PlanSeguroDTO>> getAllPlanesSeguro() {
        List<PlanSeguroDTO> planesSeguro = planSeguroService.getAllPlanesSeguro();
        return ResponseEntity.ok(planesSeguro);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PlanSeguroDTO> getPlanSeguroById(@PathVariable Long id) {
        PlanSeguroDTO planSeguro = planSeguroService.getPlanSeguroById(id);
        return ResponseEntity.ok(planSeguro);
    }
    
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<PlanSeguroDTO> getPlanSeguroByNombre(@PathVariable String nombre) {
        PlanSeguroDTO planSeguro = planSeguroService.getPlanSeguroByNombre(nombre);
        return ResponseEntity.ok(planSeguro);
    }
    
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<PlanSeguroDTO>> getPlanesSeguroByTipo(@PathVariable String tipo) {
        List<PlanSeguroDTO> planesSeguro = planSeguroService.getPlanesSeguroByTipo(tipo);
        return ResponseEntity.ok(planesSeguro);
    }
    
    @PostMapping
    public ResponseEntity<PlanSeguroDTO> createPlanSeguro(@Valid @RequestBody PlanSeguroDTO planSeguroDTO) {
        PlanSeguroDTO createdPlanSeguro = planSeguroService.createPlanSeguro(planSeguroDTO);
        return new ResponseEntity<>(createdPlanSeguro, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PlanSeguroDTO> updatePlanSeguro(
            @PathVariable Long id, 
            @Valid @RequestBody PlanSeguroDTO planSeguroDTO) {
        PlanSeguroDTO updatedPlanSeguro = planSeguroService.updatePlanSeguro(id, planSeguroDTO);
        return ResponseEntity.ok(updatedPlanSeguro);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlanSeguro(@PathVariable Long id) {
        planSeguroService.deletePlanSeguro(id);
        return ResponseEntity.noContent().build();
    }
}
