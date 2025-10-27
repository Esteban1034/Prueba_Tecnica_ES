package com.esteban.prueba_tecnica.imp;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esteban.prueba_tecnica.repository.TarjetaRepositoy;
import com.esteban.prueba_tecnica.service.TarjetaService;
import com.esteban.prueba_tecnica.util.HashUtils;
import com.esteban.prueba_tecnica.model.EstadoTarjeta;
import com.esteban.prueba_tecnica.model.Tarjeta;
import com.esteban.prueba_tecnica.exepcion.*;
import java.util.Optional;
import java.util.Random;


@Service
public class TarjetaServiceImp implements TarjetaService {
    private final TarjetaRepositoy repo;
    private final Random rand = new Random();


    public TarjetaServiceImp(TarjetaRepositoy repo) {
    this.repo = repo;
    }


    @Override
    @Transactional
    public Tarjeta create(Tarjeta Tarjeta) {
    // validaciones básicas (Pan length, telefono, etc) se apoyan en anotaciones JSR-380
    int validation = rand.nextInt(100) + 1; // 1..100
    Tarjeta.setValidationNumber(validation);
    String id = HashUtils.hashPanAndDate(Tarjeta.getPan());
    Tarjeta.setIdentifier(id);
    Tarjeta.setEstado(EstadoTarjeta.CREADA);
    Tarjeta.setActive(true);
    Tarjeta saved = repo.save(Tarjeta);
    // en la respuesta el PAN se enmascara en el controller
    return saved;
    }


    @Override
    @Transactional
    public Tarjeta enroll(String identifier, Integer validationNumber) {
    Optional<Tarjeta> op = repo.findById(identifier);
    if (op.isEmpty()) throw new NotFoundException("Tarjeta no existe");
    Tarjeta c = op.get();
    if (!c.isActive()) throw new BadRequestException("Tarjeta inactiva");
    if (!c.getValidationNumber().equals(validationNumber)) {
    throw new BadRequestException("Número de validación inválido");
    }
    c.setEstado(EstadoTarjeta.ENROLADA);
    repo.save(c);
    return c;
    }


    @Override
    public Tarjeta find(String identifier) {
    return repo.findById(identifier).orElseThrow(() -> new NotFoundException("Tarjeta no existe"));
    }


    @Override
    @Transactional
    public boolean delete(String identifier) {
        var op = repo.findById(identifier);
        if (op.isEmpty()) return false;
        Tarjeta c = op.get();
        c.setEstado(EstadoTarjeta.INACTIVA);
        c.setActive(false);
        repo.save(c);
        return true;
    }
}