package com.ImamKhan.ECommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ImamKhan.ECommerce.Dtos.JwtRequest;
import com.ImamKhan.ECommerce.Dtos.JwtResponse;
import com.ImamKhan.ECommerce.Dtos.UserDto;
import com.ImamKhan.ECommerce.Security.JwtHelper;
import com.ImamKhan.ECommerce.Service.CustomerDetailsService;
import com.ImamKhan.ECommerce.Service.UserService;

@RequestMapping("/login")
@RestController
public class LoginController 
{
	@Autowired
	AuthenticationManager manager;
	
	@Autowired
	UserService service;
	
	@Autowired
	JwtHelper helper;
	
	@Autowired
	CustomerDetailsService customerDetailsService;
	
	public void doAuthenticate(JwtRequest jwtRequest)
	{
		UsernamePasswordAuthenticationToken authentication 
		= new UsernamePasswordAuthenticationToken(jwtRequest.getEmail(), jwtRequest.getPassword());
		manager.authenticate(authentication);
	}
	
	@PostMapping
	public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest jwtRequest)
	{
		
		this.doAuthenticate(jwtRequest);
		UserDto dto = this.service.getUserByEmail(jwtRequest.getEmail());
		
		JwtResponse response = new JwtResponse();
		response.setDto(dto);
		
		UserDetails user = this.customerDetailsService.loadUserByUsername(jwtRequest.getEmail());
		
		String token = this.helper.generateToken(user);
		
		response.setToken(token);
		
		return new ResponseEntity<JwtResponse>(response, HttpStatus.OK);
	}

}
