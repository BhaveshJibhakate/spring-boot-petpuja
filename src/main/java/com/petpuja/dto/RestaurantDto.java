package com.petpuja.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDto {

	private Integer rest_id;
	private String name;
	private String phone;
	private String address;
	private double rating;
	private String image;
	private boolean is_accepting_orders;
	private String ownerName;
}
