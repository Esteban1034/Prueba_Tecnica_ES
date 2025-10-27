package com.esteban.prueba_tecnica.service;

import com.esteban.prueba_tecnica.model.Tarjeta;

public interface TarjetaService {
Tarjeta create(Tarjeta Tarjeta);
Tarjeta enroll(String identifier, Integer validationNumber);
Tarjeta find(String identifier);
boolean delete(String identifier);
}