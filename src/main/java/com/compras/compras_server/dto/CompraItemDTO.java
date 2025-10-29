package com.compras.compras_server.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CompraItemDTO {
    private String nombreProducto;
    private String imagenUrl;
    private Integer cantidad;
    private BigDecimal precioUnitario;

}
