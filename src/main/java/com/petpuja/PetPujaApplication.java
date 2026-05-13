package com.petpuja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PetPujaApplication {

	public static void main(String[] args) {
		SpringApplication.run(PetPujaApplication.class, args);
	}

}

//
//@Configuration — App ke liye config define karta hai
//
//@EnableAutoConfiguration — Spring Boot ko bolta hai automatic config karne ke liye
//
//@ComponentScan — Automatically scan karta hai com.petpuja aur uske andar ke sub-packages ko (controllers, services, etc.)