package com.ads.order.dto;


import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private Long customerId;
    private List<OrderLineRequest> orderLines;
}
