package com.compras.compras_server.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.compras.compras_server.dto.CompraDTO;
import com.compras.compras_server.model.Compra;
import com.compras.compras_server.model.CompraItem;
import com.compras.compras_server.service.CompraService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/compras")
@RequiredArgsConstructor
public class CompraController {
    
    private final CompraService compraService;

    @PostMapping("/{usuarioId}")
    public Compra realizarCompra(@PathVariable Integer usuarioId, @RequestBody List<CompraItem> items) {
        return compraService.registrarCompra(usuarioId, items);
    }

    @GetMapping("/{usuarioId}")
    public List<CompraDTO> verCompras(@PathVariable Integer usuarioId) {
    return compraService.obtenerComprasPorUsuario(usuarioId);
    }

}
