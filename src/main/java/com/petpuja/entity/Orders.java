package com.petpuja.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer order_id;
	@ManyToOne
	@JoinColumn(name="customer_id",nullable=false)
	private Users customer;
	@ManyToOne
	@JoinColumn(name="rest_id",nullable=false)
	private Restaurant restaurant;
	
	@ManyToOne
	@JoinColumn(name="delivery_person_id",nullable=true)
	private Users delivery_person;
	
	private BigDecimal amount;
	private String order_status;
	
	private String payment_status;
	
	private String address;
	
	@OneToMany(mappedBy = "order")
	private List<OrderItem> items;
	
	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;
}
