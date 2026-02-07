package ec.edu.espe.polizaservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PolizaDTO {
    
    private Long id;
    
    @NotBlank(message = "El número de póliza es obligatorio")
    @Size(max = 50, message = "El número de póliza no puede exceder 50 caracteres")
    private String numeroPoliza;
    
    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;
    
    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate fechaFin;
    
    @NotNull(message = "La prima mensual es obligatoria")
    private Double primaMensual;
    
    private String estado;
    
    private Long clienteId;
    private String clienteNombres;
    private String clienteIdentificacion;
    
    private Long planSeguroId;
    private String planSeguroNombre;
    private String planSeguroTipo;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNumeroPoliza() {
        return numeroPoliza;
    }
    
    public void setNumeroPoliza(String numeroPoliza) {
        this.numeroPoliza = numeroPoliza;
    }
    
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    
    public LocalDate getFechaFin() {
        return fechaFin;
    }
    
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
    
    public Double getPrimaMensual() {
        return primaMensual;
    }
    
    public void setPrimaMensual(Double primaMensual) {
        this.primaMensual = primaMensual;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Long getClienteId() {
        return clienteId;
    }
    
    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
    
    public String getClienteNombres() {
        return clienteNombres;
    }
    
    public void setClienteNombres(String clienteNombres) {
        this.clienteNombres = clienteNombres;
    }
    
    public String getClienteIdentificacion() {
        return clienteIdentificacion;
    }
    
    public void setClienteIdentificacion(String clienteIdentificacion) {
        this.clienteIdentificacion = clienteIdentificacion;
    }
    
    public Long getPlanSeguroId() {
        return planSeguroId;
    }
    
    public void setPlanSeguroId(Long planSeguroId) {
        this.planSeguroId = planSeguroId;
    }
    
    public String getPlanSeguroNombre() {
        return planSeguroNombre;
    }
    
    public void setPlanSeguroNombre(String planSeguroNombre) {
        this.planSeguroNombre = planSeguroNombre;
    }
    
    public String getPlanSeguroTipo() {
        return planSeguroTipo;
    }
    
    public void setPlanSeguroTipo(String planSeguroTipo) {
        this.planSeguroTipo = planSeguroTipo;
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
