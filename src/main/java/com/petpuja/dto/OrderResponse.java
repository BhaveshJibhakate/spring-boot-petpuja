package com.petpuja.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
  
	private Integer id;
	private String address;
	private BigDecimal amount;
	private String order_status;
	private String payment_status;
	private String customerName;
	private String customerPhone;
	private String RestaurantName;
}
