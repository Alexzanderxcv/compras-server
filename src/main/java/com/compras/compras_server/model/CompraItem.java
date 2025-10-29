package com.compras.compras_server.model;

import java.math.BigDecimal;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "compra_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraItem {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer productoId;
    private Integer cantidad;
    private BigDecimal precioUnitario;

   @ManyToOne
    @JoinColumn(name = "compra_id")
    @JsonBackReference
    private Compra compra;
}
