package com.ImamKhan.ECommerce.Security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ImamKhan.ECommerce.Service.CustomerDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	@Autowired
	JwtHelper helper;
	
	@Autowired
	CustomerDetailsService customerDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String header = request.getHeader("Authorization");
		
		String username = null;
		String token = null;
		
		if(header != null && header.startsWith("Bearer"))
		{
			token = header.substring(7);
			username = this.helper.getUsernameFromToken(token);
			System.out.println("email "+username);
		}
		
		if(username != null && SecurityContextHolder.getContext().getAuthentication() == null)
		{
			UserDetails user = this.customerDetailsService.loadUserByUsername(username);
			
			Boolean validToken = this.helper.validateToken(token, user);
			
			if(validToken)
			{
				UsernamePasswordAuthenticationToken authenticationToken 
				= new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
				
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
				System.out.println("Authentication successfull");
			}
			else
			{
				System.out.println("Invalid Token!");
			}
			
//			UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken 
//			= new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
		}
		
		filterChain.doFilter(request, response);
		
	}

}
