package com.compras.compras_server.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class CompraDTO {
    private Integer id;
    private LocalDateTime fecha;
    private BigDecimal total;
    private List<CompraItemDTO> items;

}
