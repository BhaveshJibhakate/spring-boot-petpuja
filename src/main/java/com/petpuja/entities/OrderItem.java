package com.petpuja.entities;

import java.math.BigDecimal;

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
@Table(name = "order_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer order_item_id;
	@ManyToOne
	@JoinColumn(name="order_id",nullable=false)
	private Orders order;
	@ManyToOne
	@JoinColumn(name="menu_item_id",nullable=false)
	private MenuItem menuitem;
	
	private int qty;
	
	private BigDecimal price;
}
