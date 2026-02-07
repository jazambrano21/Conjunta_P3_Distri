package ec.edu.espe.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "planes_seguro")
public class PlanSeguro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre del plan es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @NotNull(message = "El tipo de seguro es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoSeguro tipo;
    
    @NotNull(message = "La prima base es obligatoria")
    @Column(nullable = false)
    private Double primaBase;
    
    @NotNull(message = "La cobertura máxima es obligatoria")
    @Column(nullable = false)
    private Double coberturaMax;
    
    @OneToMany(mappedBy = "planSeguro", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Poliza> polizas;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public enum TipoSeguro {
        VIDA,
        AUTO,
        SALUD
    }
    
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
    
    public TipoSeguro getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoSeguro tipo) {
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
    
    public List<Poliza> getPolizas() {
        return polizas;
    }
    
    public void setPolizas(List<Poliza> polizas) {
        this.polizas = polizas;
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
