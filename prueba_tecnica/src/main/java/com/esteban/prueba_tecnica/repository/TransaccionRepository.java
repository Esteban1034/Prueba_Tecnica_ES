package com.esteban.prueba_tecnica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.esteban.prueba_tecnica.model.Transaccion;
import java.util.Optional;


public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
Optional<Transaccion> findByReferenceNumber(String referenceNumber);
}
