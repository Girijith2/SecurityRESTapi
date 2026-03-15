package com.example.securityDemo.security;

import java.beans.BeanProperty;
import java.security.Provider;

import com.example.securityDemo.entity.Userentity;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfAuthenticationStrategy;
import org.springframework.security.web.util.matcher.AnyRequestMatcher;
import com.example.securityDemo.jpaRepository.repository;
import com.example.securityDemo.jwtFilter.jwtFilter;

import ch.qos.logback.core.net.LoginAuthenticator;

@Configuration
public class config {

	@Bean
	public SecurityFilterChain chain(HttpSecurity http,jwtFilter filter) {
		http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
		http.csrf(csrf -> csrf.disable());
		http.formLogin(Customizer.withDefaults());
		http.httpBasic(Customizer.withDefaults());
		
		http.authorizeHttpRequests(request -> request
		.requestMatchers("/main/admin").hasRole("ADMIN")
		.requestMatchers("/main/user").hasAnyRole("ADMIN","USER")
		.requestMatchers("/register/**","/login1").permitAll()
		.anyRequest().authenticated()
		);
		
		return http.build();
	}
	
	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailsService customUserDetailsService , PasswordEncoder encoder) {
		
		DaoAuthenticationProvider dao=new DaoAuthenticationProvider(customUserDetailsService);
		dao.setPasswordEncoder(encoder);
		return dao;
		
	}
	
	@Bean
	public UserDetailsService userDetailsService(repository repo) {
		
		UserDetailsService customUserDetailsService=new UserDetailsService() {
			
			@Override
			public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
				
				Userentity user = repo.findByName(username)
				        .orElseThrow(() ->
				            new UsernameNotFoundException("User not found"));
				
				UserDetails user1=org.springframework.security.core.userdetails.User.withUsername(username)
						.password(user.getPassword())
						.roles(user.getRole())
						.build();
				return user1;
			}
		};
		return customUserDetailsService;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) {
		return authenticationConfiguration.getAuthenticationManager();
	}
}
