package com.compras.compras_server.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "carrito-server")
public interface CarritoClient {
    @DeleteMapping("/carrito/{usuarioId}")
    void vaciarCarrito(@PathVariable Integer usuarioId);


}
