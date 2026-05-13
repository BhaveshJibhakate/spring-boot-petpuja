package com.petpuja.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDto {

	private Integer restId;
	private String address;
	
	private List<OrderItemDto> items;
}
