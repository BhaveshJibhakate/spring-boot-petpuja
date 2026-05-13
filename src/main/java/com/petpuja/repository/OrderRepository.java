package com.petpuja.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.petpuja.entities.Orders;
@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {
	
	@Query("SELECT o FROM Orders o WHERE o.restaurant.owner.id = :ownerId ORDER BY o.createdAt DESC")
	List<Orders> findOrdersByOwnerId(@Param("ownerId") Integer ownerId);


}
