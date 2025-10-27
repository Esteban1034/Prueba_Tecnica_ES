package com.esteban.prueba_tecnica.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "Transaccions")
public class Transaccion {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(nullable = false)
private String cardIdentifier; // referencia a Card.identifier


@Column(nullable = false)
@Pattern(regexp = "\\d{6}")
private String referenceNumber;


@Column(nullable = false)
private Double total;


private String address;


@Enumerated(EnumType.STRING)
private EstadoTransaccion estado = EstadoTransaccion.RECHAZADA;


private LocalDateTime createdAt = LocalDateTime.now();


public Long getId() {
    return id;
}


public void setId(Long id) {
    this.id = id;
}


public String getCardIdentifier() {
    return cardIdentifier;
}


public void setCardIdentifier(String cardIdentifier) {
    this.cardIdentifier = cardIdentifier;
}


public String getReferenceNumber() {
    return referenceNumber;
}


public void setReferenceNumber(String referenceNumber) {
    this.referenceNumber = referenceNumber;
}


public Double getTotal() {
    return total;
}


public void setTotal(Double total) {
    this.total = total;
}


public String getAddress() {
    return address;
}


public void setAddress(String address) {
    this.address = address;
}


public EstadoTransaccion getEstado() {
    return estado;
}


public void setEstado(EstadoTransaccion estado) {
    this.estado = estado;
}


public LocalDateTime getCreatedAt() {
    return createdAt;
}


public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}


@Override
public String toString() {
    return "Transaccion [id=" + id + ", cardIdentifier=" + cardIdentifier + ", referenceNumber=" + referenceNumber
            + ", total=" + total + ", address=" + address + ", estado=" + estado + ", createdAt=" + createdAt + "]";
}



}
