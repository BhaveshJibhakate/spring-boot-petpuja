package com.petpuja.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.petpuja.entities.MenuItem;
@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Integer>{

	 List<MenuItem> findByRestaurantRestId(Integer restId);
	 
	 @Query("SELECT m FROM MenuItem m WHERE m.restaurant.owner.id = :ownerId")
	    List<MenuItem> findMenuItemsByOwnerId(@Param("ownerId") Integer ownerId);
}
