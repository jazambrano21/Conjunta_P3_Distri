package ec.edu.espe.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class PlanSeguroDTO {
    
    private Long id;
    
    @NotBlank(message = "El nombre del plan es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombre;
    
    @NotNull(message = "El tipo de seguro es obligatorio")
    private String tipo;
    
    @NotNull(message = "La prima base es obligatoria")
    private Double primaBase;
    
    @NotNull(message = "La cobertura máxima es obligatoria")
    private Double coberturaMax;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public Double getPrimaBase() {
        return primaBase;
    }
    
    public void setPrimaBase(Double primaBase) {
        this.primaBase = primaBase;
    }
    
    public Double getCoberturaMax() {
        return coberturaMax;
    }
    
    public void setCoberturaMax(Double coberturaMax) {
        this.coberturaMax = coberturaMax;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
