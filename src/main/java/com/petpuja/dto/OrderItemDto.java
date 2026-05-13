package com.petpuja.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {
  
	private Integer menuItemId;
	private int qty;
	private BigDecimal price;
}
