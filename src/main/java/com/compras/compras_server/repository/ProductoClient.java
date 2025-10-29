package com.compras.compras_server.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.compras.compras_server.dto.ProductoDTO;

@FeignClient(name = "productos-server") 
public interface ProductoClient {
    @GetMapping("/productos/{id}")
    ProductoDTO obtenerProducto(@PathVariable Integer id);

}
