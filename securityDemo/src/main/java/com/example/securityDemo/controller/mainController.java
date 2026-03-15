package com.example.securityDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.securityDemo.jpaRepository.repository;

@RestController
@RequestMapping("/main")
public class mainController {

	@Autowired
	private repository repo;
	
	@GetMapping("/user")
	public String user() {
		return "user";
	}
	
	@GetMapping("/admin")
	public String admin() {
		return "admin";
	}
	
	@PutMapping("/delete/{id}")
	public ResponseEntity delete(@PathVariable Integer id) {
		repo.deleteById(id);
		return ResponseEntity.ok("deleted");
	}
	
}
