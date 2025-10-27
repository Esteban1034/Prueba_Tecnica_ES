package com.esteban.prueba_tecnica.imp;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.esteban.prueba_tecnica.model.Tarjeta;
import com.esteban.prueba_tecnica.model.Transaccion;
import com.esteban.prueba_tecnica.repository.TarjetaRepositoy;
import com.esteban.prueba_tecnica.repository.TransaccionRepository;
import com.esteban.prueba_tecnica.service.TransaccionService;
import com.esteban.prueba_tecnica.exepcion.*;
import com.esteban.prueba_tecnica.model.EstadoTarjeta;
import com.esteban.prueba_tecnica.model.EstadoTransaccion;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransaccionServiceImp implements TransaccionService {
    private final TransaccionRepository repo;
    private final TarjetaRepositoy TarjetaRepo;


    public TransaccionServiceImp(TransaccionRepository repo, TarjetaRepositoy TarjetaRepo) {
        this.repo = repo;
        this.TarjetaRepo = TarjetaRepo;
    }


    @Override
    @Transactional
    public Transaccion createTransaccion(Transaccion Transaccion) {
        // Verificar tarjeta
        Tarjeta Tarjeta = TarjetaRepo.findById(Transaccion.getCardIdentifier())
        .orElseThrow(() -> new NotFoundException("Tarjeta no existe"));
        if (Tarjeta.getEstado() != EstadoTarjeta.ENROLADA) {
        throw new BadRequestException("Tarjeta no enrolada");
        }
        // aprobar
        Transaccion.setEstado(EstadoTransaccion.APROBADA);
        Transaccion.setCreatedAt(LocalDateTime.now());
        Transaccion saved = repo.save(Transaccion);
        return saved;
    }


    @Override
    @Transactional
    public Transaccion annulTransaccion(String identifier, String referenceNumber, Double total) {
            // buscar transacción por referencia
        Optional<Transaccion> opt = repo.findByReferenceNumber(referenceNumber);
        if (opt.isEmpty()) throw new NotFoundException("numero de referencia inválido");
        Transaccion t = opt.get();
        if (!t.getCardIdentifier().equals(identifier)) throw new BadRequestException("No se puede anular transacción");
        // verificar tiempo (<5 minutos)
        Duration diff = Duration.between(t.getCreatedAt(), LocalDateTime.now());
        if (diff.toMinutes() >= 5) throw new BadRequestException("No se puede anular transacción");
        t.setEstado(EstadoTransaccion.ANULADA);
        repo.save(t);
        return t;
    }
}
