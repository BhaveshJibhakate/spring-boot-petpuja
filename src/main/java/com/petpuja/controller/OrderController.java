package com.petpuja.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.petpuja.dto.OrderItemDto;
import com.petpuja.dto.OrderRequestDto;
import com.petpuja.entities.MenuItem;
import com.petpuja.entities.OrderItem;
import com.petpuja.entities.Orders;
import com.petpuja.entities.Restaurant;
import com.petpuja.entities.Users;
import com.petpuja.repository.MenuItemRepository;
import com.petpuja.repository.OrderItemRepository;
import com.petpuja.repository.OrderRepository;
import com.petpuja.repository.RestaurantRepository;
import com.petpuja.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class OrderController {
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

	@PostMapping("user/place-order")
	@Transactional
	public String placeOrder(@RequestBody OrderRequestDto orderRequestDto) {
		System.out.println(orderRequestDto);
		Orders order = new Orders();
		
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		System.out.println("printing auth in ordercontroller"+auth);
		Restaurant restaurant = restaurantRepository.findById(orderRequestDto.getRestId())
				.orElseThrow(() -> new RuntimeException("Restaurant Not found"));
		
		Users customer = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User Not found"));
		
		order.setAddress(orderRequestDto.getAddress());
		order.setCustomer(customer);
		order.setRestaurant(restaurant);
		order.setOrder_status("Placed");
		order.setPayment_status("Paid");
		Orders savedOrder=orderRepository.save(order);

		BigDecimal total = BigDecimal.ZERO;
		List<OrderItem> orderItems = new ArrayList<>();

		for (OrderItemDto dto : orderRequestDto.getItems()) {
			MenuItem menuItem = menuItemRepository.findById(dto.getMenuItemId())
					.orElseThrow(() -> new RuntimeException("Item not found"));
			BigDecimal itemTotal=menuItem.getPrice().multiply(BigDecimal.valueOf(dto.getQty()));
			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(savedOrder);
			orderItem.setMenuitem(menuItem);
			orderItem.setQty(dto.getQty());
			orderItem.setPrice(menuItem.getPrice().multiply(BigDecimal.valueOf(dto.getQty())));
			
			total=total.add(itemTotal);
			orderItems.add(orderItem);
			

		}
		orderItemRepository.saveAll(orderItems);
		savedOrder.setAmount(total);
		return "Order Placed Successfully";
	}
	
	@GetMapping("/owner/order")
	public ResponseEntity<List<Orders>> getOrderDetails(Authentication auth){
		
		String email=auth.getName();
		Users owner=userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("order not found"));
		List<Orders> orders=orderRepository.findOrdersByOwnerId(owner.getId());
		return ResponseEntity.ok(orders);
	}
	
	@GetMapping("/owner/order-details/{order_id}")
	public ResponseEntity<List<OrderItem>> getOrderDetailsById(@PathVariable Integer order_id){
		Orders order=orderRepository.findById(order_id).orElseThrow(()->new RuntimeException("Order not found"));
		List<OrderItem> orderitem=orderItemRepository.findByOrder(order);
		return ResponseEntity.ok(orderitem);
	}
	

}
