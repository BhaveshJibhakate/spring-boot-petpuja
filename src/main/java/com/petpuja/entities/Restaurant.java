package com.petpuja.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "restaurants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer restId;
	private String name;
	private String phone;
	private String address;
	private Double rating;
	private String image;
	private Boolean is_accepting_orders;
	
	@ManyToOne
	@JoinColumn(name="owner_id",nullable=false)
	private Users owner;

	@CreationTimestamp
	private LocalDateTime createdAt;

}
