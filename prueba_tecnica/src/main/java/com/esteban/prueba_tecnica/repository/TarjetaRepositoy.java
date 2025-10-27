package com.esteban.prueba_tecnica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.esteban.prueba_tecnica.model.Tarjeta;


public interface TarjetaRepositoy extends JpaRepository<Tarjeta, String> {
}
