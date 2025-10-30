package com.ads.order.dto;


import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderLineRequest {
    private Long productId;
    private Integer quantity;
    private BigDecimal priceAtTimeOfOrder;
}
