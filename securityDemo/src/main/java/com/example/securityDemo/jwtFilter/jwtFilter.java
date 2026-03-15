package com.example.securityDemo.jwtFilter;

import java.io.IOException;
import java.net.Authenticator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.securityDemo.jwtToken.jwtToken;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class jwtFilter extends OncePerRequestFilter{

	@Autowired
	private jwtToken jwtToken;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String auth=request.getHeader("Authorization");
		String token=null;
		
		if(auth != null && auth.startsWith("Bearer ")) {
			token=auth.substring(7);
			System.out.println("AUTH HEADER = " + auth);
			
		if(jwtToken.validate(token)) {
			 String name=jwtToken.UserName(token);
			 String role=jwtToken.role(token);
			 
			 SimpleGrantedAuthority roles = new SimpleGrantedAuthority(role);
			          
			 Authentication authentication = new UsernamePasswordAuthenticationToken(name,null,List.of(roles));
			 
			 SecurityContextHolder.getContext().setAuthentication(authentication); 
		}else {
			response.setStatus(HttpStatus.NOT_ACCEPTABLE.value());
		}
	}else{
			System.out.println(new Throwable("empty token"));
		}
	  filterChain.doFilter(request, response);
	}
}
