package com.compras.compras_server.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.compras.compras_server.dto.CompraDTO;
import com.compras.compras_server.dto.CompraItemDTO;
import com.compras.compras_server.dto.ProductoDTO;
import com.compras.compras_server.model.Compra;
import com.compras.compras_server.model.CompraItem;
import com.compras.compras_server.repository.CarritoClient;
import com.compras.compras_server.repository.CompraRepository;
import com.compras.compras_server.repository.ProductoClient;


@Service
@RequiredArgsConstructor
public class CompraService {
    private final CompraRepository compraRepository;
    private final CarritoClient carritoClient;
    private final ProductoClient productoClient;

    public Compra registrarCompra(Integer usuarioId, List<CompraItem> items) {
        Compra compra = new Compra();
        compra.setUsuarioId(usuarioId);
        compra.setFecha(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;
        for (CompraItem item : items) {
            item.setCompra(compra);
            total = total.add(item.getPrecioUnitario().multiply(BigDecimal.valueOf(item.getCantidad())));
        }
        compra.setItems(items);
        compra.setTotal(total);

        Compra nuevaCompra = compraRepository.save(compra);

        carritoClient.vaciarCarrito(usuarioId); // Llamada a microservicio carrito

        return nuevaCompra;
    }

    public List<CompraDTO> obtenerComprasPorUsuario(Integer usuarioId) {
    List<Compra> compras = compraRepository.findByUsuarioId(usuarioId);

    return compras.stream().map(compra -> {
        CompraDTO dto = new CompraDTO();
        dto.setId(compra.getId());
        dto.setFecha(compra.getFecha());
        dto.setTotal(compra.getTotal());

        List<CompraItemDTO> items = compra.getItems().stream().map(item -> {
            ProductoDTO producto = productoClient.obtenerProducto(item.getProductoId());

            CompraItemDTO itemDTO = new CompraItemDTO();
            itemDTO.setNombreProducto(producto.getNombre());
            itemDTO.setImagenUrl(producto.getImagenUrl());
            itemDTO.setCantidad(item.getCantidad());
            itemDTO.setPrecioUnitario(item.getPrecioUnitario());
            return itemDTO;
        }).toList();

        dto.setItems(items);
        return dto;
    }).toList();
}

}
