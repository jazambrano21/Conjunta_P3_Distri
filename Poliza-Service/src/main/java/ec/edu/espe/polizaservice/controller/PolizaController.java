package ec.edu.espe.polizaservice.controller;

import ec.edu.espe.polizaservice.dto.PolizaDTO;
import ec.edu.espe.polizaservice.service.PolizaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/polizas")
@CrossOrigin(origins = "*")
public class PolizaController {
    
    @Autowired
    private PolizaService polizaService;
    
    @GetMapping
    public ResponseEntity<List<PolizaDTO>> getAllPolizas() {
        List<PolizaDTO> polizas = polizaService.getAllPolizas();
        return ResponseEntity.ok(polizas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PolizaDTO> getPolizaById(@PathVariable Long id) {
        PolizaDTO poliza = polizaService.getPolizaById(id);
        return ResponseEntity.ok(poliza);
    }
    
    @GetMapping("/numero/{numeroPoliza}")
    public ResponseEntity<PolizaDTO> getPolizaByNumero(@PathVariable String numeroPoliza) {
        PolizaDTO poliza = polizaService.getPolizaByNumero(numeroPoliza);
        return ResponseEntity.ok(poliza);
    }
    
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PolizaDTO>> getPolizasByClienteId(@PathVariable Long clienteId) {
        List<PolizaDTO> polizas = polizaService.getPolizasByClienteId(clienteId);
        return ResponseEntity.ok(polizas);
    }
    
    @GetMapping("/plan/{planSeguroId}")
    public ResponseEntity<List<PolizaDTO>> getPolizasByPlanSeguroId(@PathVariable Long planSeguroId) {
        List<PolizaDTO> polizas = polizaService.getPolizasByPlanSeguroId(planSeguroId);
        return ResponseEntity.ok(polizas);
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PolizaDTO>> getPolizasByEstado(@PathVariable String estado) {
        List<PolizaDTO> polizas = polizaService.getPolizasByEstado(estado);
        return ResponseEntity.ok(polizas);
    }
    
    @GetMapping("/cliente/{clienteId}/activas")
    public ResponseEntity<List<PolizaDTO>> getPolizasActivasByCliente(@PathVariable Long clienteId) {
        List<PolizaDTO> polizas = polizaService.getPolizasActivasByCliente(clienteId);
        return ResponseEntity.ok(polizas);
    }
    
    @GetMapping("/prima/rango")
    public ResponseEntity<List<PolizaDTO>> getPolizasPorRangoPrima(
            @RequestParam Double min, 
            @RequestParam Double max) {
        List<PolizaDTO> polizas = polizaService.getPolizasPorRangoPrima(min, max);
        return ResponseEntity.ok(polizas);
    }
    
    @PostMapping
    public ResponseEntity<PolizaDTO> createPoliza(@Valid @RequestBody PolizaDTO polizaDTO) {
        PolizaDTO createdPoliza = polizaService.createPoliza(polizaDTO);
        return new ResponseEntity<>(createdPoliza, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PolizaDTO> updatePoliza(
            @PathVariable Long id, 
            @Valid @RequestBody PolizaDTO polizaDTO) {
        PolizaDTO updatedPoliza = polizaService.updatePoliza(id, polizaDTO);
        return ResponseEntity.ok(updatedPoliza);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoliza(@PathVariable Long id) {
        polizaService.deletePoliza(id);
        return ResponseEntity.noContent().build();
    }
}
