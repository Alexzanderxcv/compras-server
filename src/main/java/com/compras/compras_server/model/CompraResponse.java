package com.compras.compras_server.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CompraResponse {
    private Integer id;
    private LocalDateTime fecha;
    private BigDecimal total;
    private List<CompraItemResponse> items;

}
