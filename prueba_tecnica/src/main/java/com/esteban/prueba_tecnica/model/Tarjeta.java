package com.esteban.prueba_tecnica.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "Tarjetas")
public class Tarjeta {
    @Id
    private String identifier; // hash generado


    @Column(nullable = false)
    @Size(min = 16, max = 19)
    private String pan;


    @Column(nullable = false)
    private String titular;


    @Column(nullable = false)
    @Size(min = 10, max = 15)
    private String cedula;


    @Column(nullable = false)
    @Pattern(regexp = "^(Credito|Debito)$", message = "Tipo debe ser 'Credito' o 'Debito'")
    private String tipo;


    @Column(nullable = false)
    @Size(min = 10, max = 10)
    private String telefono;


    private Integer validationNumber; // 1..100


    @Enumerated(EnumType.STRING)
    private EstadoTarjeta estado = EstadoTarjeta.CREADA;


    private LocalDateTime createdAt = LocalDateTime.now();


    private boolean active = true; 


    public Tarjeta() {}


    public String getIdentifier() {
        return identifier;
    }


    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }


    public String getPan() {
        return pan;
    }


    public void setPan(String pan) {
        this.pan = pan;
    }


    public String getTitular() {
        return titular;
    }


    public void setTitular(String titular) {
        this.titular = titular;
    }


    public String getCedula() {
        return cedula;
    }


    public void setCedula(String cedula) {
        this.cedula = cedula;
    }


    public String getTipo() {
        return tipo;
    }


    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


    public String getTelefono() {
        return telefono;
    }


    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }


    public Integer getValidationNumber() {
        return validationNumber;
    }


    public void setValidationNumber(Integer validationNumber) {
        this.validationNumber = validationNumber;
    }


    public EstadoTarjeta getEstado() {
        return estado;
    }


    public void setEstado(EstadoTarjeta estado) {
        this.estado = estado;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    public boolean isActive() {
        return active;
    }


    public void setActive(boolean active) {
        this.active = active;
    }


    @Override
    public String toString() {
        return "Tarjeta [identifier=" + identifier + ", pan=" + pan + ", titular=" + titular + ", cedula=" + cedula
                + ", tipo=" + tipo + ", telefono=" + telefono + ", validationNumber=" + validationNumber + ", estado="
                + estado + ", createdAt=" + createdAt + ", active=" + active + "]";
    }


}