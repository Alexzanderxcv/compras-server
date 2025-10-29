package com.compras.compras_server.model;

import lombok.Data;

@Data
public class CompraItemResponse {
    private Integer productoId;
    private String nombre;
    private String imagenUrl;
    private Integer cantidad;
    private Double precioUnitario;
    private Double precioTotal;

}
