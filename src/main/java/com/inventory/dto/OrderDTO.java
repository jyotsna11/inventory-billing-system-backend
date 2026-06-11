package com.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private String orderNumber;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private List<OrderItemDTO> items;
    private BigDecimal totalAmount;
    private String status;
}

@Data
class OrderItemDTO {
    private Long id;
    private Long productId;
    private Integer quantity;
    private java.math.BigDecimal unitPrice;
}