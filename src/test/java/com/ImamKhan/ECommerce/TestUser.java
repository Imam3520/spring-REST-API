package com.ImamKhan.ECommerce;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Repository;

import com.ImamKhan.ECommerce.Dtos.UserDto;
import com.ImamKhan.ECommerce.Repository.UserRepository;
import com.ImamKhan.ECommerce.Service.UserService;

@SpringBootTest
public class TestUser {
	
	@Autowired
	UserService service;
	
	@Test
	public void testCreateUser()
	{
		UserDto dto = new UserDto();
		dto.setName("TestUser5");
		dto.setAge(25);
		dto.setEmail("Te45stUser5@gmail.com");
		dto.setPassword("test123");
		dto.setConfirmPassword("test123");
		dto.setPhone(456988554);
		
		UserDto user = service.createUser(dto);
		
		String userId = user.getId();
		
		assertNotNull(service.getUserById(userId));
	}
	
	@Test
	public void testAllUser()
	{
		List<UserDto> allUsers = service.getAllUsers();
		assertTrue(allUsers.size()>0);
	}
	
	@Autowired
	UserRepository repository;
	@Test
	public void testDeleteUser()
	{
		UserDto dto = new UserDto();
		dto.setName("TestUsertest");
		dto.setAge(23);
		dto.setEmail("TestUsertest@gmail.com");
		dto.setPassword("test123");
		dto.setConfirmPassword("test123");
		dto.setPhone(445457784);
		
		UserDto user = service.createUser(dto);
		
		service.DeleteUser(user.getId());
		
		assertFalse(repository.existsById(user.getId()));
	}
	
	

}
