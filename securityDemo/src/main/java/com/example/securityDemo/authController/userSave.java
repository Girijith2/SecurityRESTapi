package com.example.securityDemo.authController;

import com.example.securityDemo.entity.Userentity;

import java.net.Authenticator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.securityDemo.jpaRepository.repository;
import com.example.securityDemo.jwtToken.jwtToken;

import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
public class userSave {

	private repository repository;
    private PasswordEncoder encoder;
	private AuthenticationManager authmanager;
	private jwtToken jwtToken;

	@PostMapping("/register/user")
	public ResponseEntity UserRegister(@RequestParam String userName,@RequestParam String password) {
		Userentity user =new Userentity();
		user.setName(userName);
		user.setPassword(encoder.encode(password));
		user.setRole("user".toUpperCase());
		
		repository.save(user);
		
		return ResponseEntity.ok("successfully user saved");
	}
	
	// Direct ah object mulama set pandrathu
	
		@PostMapping("/register/utube")
		public ResponseEntity Register(@RequestBody Userentity user) {

			user.setPassword(encoder.encode(user.getPassword()));
			
			repository.save(user);
			
			return ResponseEntity.ok("successfully utube saved");
		}
	
	@PostMapping("/register/admin")
	public ResponseEntity adminRegister(@RequestParam String username,@RequestParam String password) {
		Userentity user =new Userentity();
		user.setName(username);
		user.setPassword(encoder.encode(password));
		user.setRole("admin".toUpperCase());
		
		repository.save(user);
		
		return ResponseEntity.ok("successfully admin saved");
	}
	
	//TOKEN-GENERATER
	
	@PostMapping("/login1")
	public String login(@RequestParam String username,@RequestParam String password) {
		
		Authentication authentication= authmanager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		
		if(authentication.isAuthenticated()) {
		String role = authentication.getAuthorities().stream()
			              .map(x -> x.getAuthority()).findFirst().get();
		
			String token= jwtToken.generateToken(username,role);
			return token;
		}else {
			return "userName and PassWord is inValid";
		}
	}
}
