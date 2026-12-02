package com.agrovalle.service;

import com.agrovalle.model.Producto;
import com.agrovalle.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.context.ApplicationEventPublisher;
import com.agrovalle.event.ProductoCreadoEvent;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> listarPorMunicipio(String municipio) {
        return productoRepository.findByMunicipio(municipio);
    }

    public Producto guardar(Producto producto) {

    Producto productoGuardado =
            productoRepository.save(producto);

    eventPublisher.publishEvent(
            new ProductoCreadoEvent(productoGuardado));

    return productoGuardado;
}

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}