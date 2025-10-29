package com.compras.compras_server.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.compras.compras_server.model.Compra;

public interface CompraRepository extends JpaRepository<Compra, Integer> {
    List<Compra> findByUsuarioId(Integer usuarioId);

}