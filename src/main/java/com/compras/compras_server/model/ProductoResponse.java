package com.compras.compras_server.model;

import lombok.Data;

@Data
public class ProductoResponse {
    private Integer id;
    private String nombre;
    private String imagenUrl;
    private Double precio;

}
