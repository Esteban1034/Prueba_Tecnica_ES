package com.esteban.prueba_tecnica.service;

import com.esteban.prueba_tecnica.model.Transaccion;

public interface TransaccionService {
Transaccion createTransaccion(Transaccion Transaccion);
Transaccion annulTransaccion(String identifier, String referenceNumber, Double total);
}