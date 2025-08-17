package com.ImamKhan.ECommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ImamKhan.ECommerce.Entity.User;
import com.ImamKhan.ECommerce.Repository.UserRepository;

@Service
public class CustomerDetailsService implements UserDetailsService {

	@Autowired
	UserRepository repository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User u = repository.findByEmail(username).orElseThrow(()->new RuntimeException(username+"Not exists!"));
	
		return u;
	}

}
