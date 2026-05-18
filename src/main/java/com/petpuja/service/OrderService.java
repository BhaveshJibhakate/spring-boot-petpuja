package com.petpuja.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.petpuja.dto.OrderItemDto;
import com.petpuja.dto.OrderRequestDto;
import com.petpuja.dto.OrderResponse;
import com.petpuja.entity.MenuItem;
import com.petpuja.entity.OrderItem;
import com.petpuja.entity.Orders;
import com.petpuja.entity.Restaurant;
import com.petpuja.entity.Users;
import com.petpuja.repository.MenuItemRepository;
import com.petpuja.repository.OrderItemRepository;
import com.petpuja.repository.OrderRepository;
import com.petpuja.repository.RestaurantRepository;
import com.petpuja.repository.UserRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private RestaurantRepository restaurantRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private MenuItemRepository menuItemRepository;

	// PLACE ORDER
	@Transactional
	public String placeOrder(OrderRequestDto orderRequestDto) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		String email = auth.getName();

		Restaurant restaurant = restaurantRepository.findById(orderRequestDto.getRestId())
				.orElseThrow(() -> new RuntimeException("Restaurant not found"));

		Users customer = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Orders order = new Orders();

		order.setAddress(orderRequestDto.getAddress());
		order.setCustomer(customer);
		order.setRestaurant(restaurant);
		order.setOrder_status("Placed");
		order.setPayment_status("Paid");

		Orders savedOrder = orderRepository.save(order);

		BigDecimal total = BigDecimal.ZERO;

		List<OrderItem> orderItems = new ArrayList<>();

		for (OrderItemDto dto : orderRequestDto.getItems()) {

			MenuItem menuItem = menuItemRepository.findById(dto.getMenuItemId())
					.orElseThrow(() -> new RuntimeException("Item not found"));

			BigDecimal itemTotal = menuItem.getPrice().multiply(BigDecimal.valueOf(dto.getQty()));

			OrderItem orderItem = new OrderItem();

			orderItem.setOrder(savedOrder);
			orderItem.setMenuitem(menuItem);
			orderItem.setQty(dto.getQty());
			orderItem.setPrice(itemTotal);

			total = total.add(itemTotal);

			orderItems.add(orderItem);
		}

		orderItemRepository.saveAll(orderItems);

		savedOrder.setAmount(total);

		// IMPORTANT
		orderRepository.save(savedOrder);

		return "Order placed successfully";
	}

	// GET OWNER ORDERS
	public ResponseEntity<List<Orders>> getOwnerOrders(String email) {

		Users owner = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Owner not found"));

		List<Orders> orders = orderRepository.findOrdersByOwnerId(owner.getId());

		return ResponseEntity.ok(orders);
	}

	// GET ORDER DETAILS
	public ResponseEntity<List<OrderItem>> getOrderDetailsById(Integer orderId) {

		Orders order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

		List<OrderItem> orderItems = orderItemRepository.findByOrder(order);

		return ResponseEntity.ok(orderItems);
	}
}