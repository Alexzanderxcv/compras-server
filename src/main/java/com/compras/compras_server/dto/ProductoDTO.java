package com.compras.compras_server.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductoDTO {
    private Integer id;
    private String nombre;
    private String imagenUrl;
    private String descripcion;
    private BigDecimal precio;

}
