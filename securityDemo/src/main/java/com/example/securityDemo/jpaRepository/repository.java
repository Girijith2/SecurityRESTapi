package com.example.securityDemo.jpaRepository;

import java.util.Optional;

import com.example.securityDemo.entity.Userentity;

import lombok.AllArgsConstructor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;



@Repository
public interface repository extends JpaRepository<Userentity, Integer>{
	
	 Optional<Userentity> findByName(String username);
}
