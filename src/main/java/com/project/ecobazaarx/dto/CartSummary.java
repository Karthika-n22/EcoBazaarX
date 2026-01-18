package com.project.ecobazaarx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartSummary {
    private Double totalPrice;
    private Double totalCarbon;
    private Integer itemCount;
}
