package com.example.securityDemo.jwtToken;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.securityDemo.jwtFilter.jwtFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;



@Component
@AllArgsConstructor
public class jwtToken {
	
	static final SecretKey secretKey =Keys.hmacShaKeyFor("abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz".getBytes(StandardCharsets.UTF_8)) ;
	
	public String generateToken(String userName ,String role) {
		
		
		return Jwts.builder()
				.claim("userName", userName)
				.claim("role", role) 
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
				.signWith(secretKey, SignatureAlgorithm.HS256)
				.compact();
		
	}
	
	public Claims getToken(String token) {
		return Jwts.parserBuilder() 
				.setSigningKey(secretKey)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	
	public Boolean validate(String token) {
		
		try {
			getToken(token);
			return true;
		}catch(JwtException e) {
			return false;
		}
	}
	
	public String UserName(String token) {
		Claims claims= getToken(token);
		return (String) claims.get("userName");
	}
	
	public String role(String token) {
		Claims claims= getToken(token);
		return (String) claims.get("role");
	}
}
