package com.ImamKhan.ECommerce.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ImamKhan.ECommerce.Service.CustomerDetailsService;

@Configuration
@EnableMethodSecurity
public class SecurityConfig 
{
	
	@Autowired
	CustomerDetailsService customerDetailsService;
	
	@Autowired
	JwtAuthenticationEntryPoint authenticationEntryPoint;
	
	@Autowired
	JwtAuthenticationFilter authenticationFilter;
	
//	@Bean
//	public UserDetailsService detailService()
//	{
//		UserDetails u1 = User.withUsername("Admin").password(encoder().encode("Admin123")).build();
//		UserDetails u2 = User.withUsername("Imam").password(encoder().encode("Imam123")).build();
//		UserDetails u3 = User.withUsername("Rakesh").password(encoder().encode("Rakesh123")).build();
//		
//		return new InMemoryUserDetailsManager(u1, u2, u3);
//	}
	
	@Bean
	public PasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity httpSecurity) throws Exception
	{
		httpSecurity
		.csrf(c->c.disable())
		.cors(Customizer.withDefaults())
		.authorizeHttpRequests(req->req.requestMatchers(HttpMethod.POST, "/users", "/login")
				.permitAll()
				.requestMatchers(HttpMethod.GET, "/product", "/category")
				.permitAll()
				.requestMatchers(HttpMethod.POST, "/product", "/category")
				.hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/product/**", "/category/**")
				.hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/users")
				.hasRole("ADMIN")
				.anyRequest()
				.authenticated())
				.exceptionHandling(config-> config.authenticationEntryPoint(this.authenticationEntryPoint));
		
		httpSecurity.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
		
		return httpSecurity.build();
	}
	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider()
	{
		DaoAuthenticationProvider dao = new DaoAuthenticationProvider();
		
		dao.setUserDetailsService(this.customerDetailsService);
		dao.setPasswordEncoder(encoder());
		
		return dao;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception
	{
		AuthenticationManager manager = config.getAuthenticationManager();
		return manager;
	}

}
