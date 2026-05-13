package com.petpuja.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.petpuja.entities.Users;
@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {
   
	Optional<Users> findByEmail(String email);
	List<Users> findByRole(String role);
	
	@Query("select u from Users u where u.role='owner' and u.id not in (select r.owner.id from Restaurant r)")
	List<Users> findOwnerWithoutRestaurant();
	
}
