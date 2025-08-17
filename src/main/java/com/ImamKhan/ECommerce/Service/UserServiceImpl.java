package com.ImamKhan.ECommerce.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ImamKhan.ECommerce.Dtos.UserDto;
import com.ImamKhan.ECommerce.Entity.Roles;
import com.ImamKhan.ECommerce.Entity.User;
import com.ImamKhan.ECommerce.Exception.IdNotFoundException;
import com.ImamKhan.ECommerce.Repository.RoleRepository;
import com.ImamKhan.ECommerce.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	UserRepository repository;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	RoleRepository roleRepository;

	@Override
	public UserDto createUser(UserDto dto) {
		String id = UUID.randomUUID().toString();
		dto.setId(id);
		
		User u = dtoToEntity(dto);
		Roles role = this.roleRepository.findById(1).orElseThrow();
		u.getRoles().add(role);
		
		User savedUser = repository.save(u);
		
		UserDto savedDto = entityToDto(savedUser);
		
		
		return savedDto;
	}

	@Override
	public UserDto getUserById(String id) {
		User u = repository.findById(id).orElseThrow(()-> new IdNotFoundException(id+" Not Found!"));
		
		return entityToDto(u);
	}

	@Override
	public List<UserDto> getAllUsers() {
		
		List<User> allUsers = repository.findAll();
		
		List<UserDto> userDtoList = allUsers.stream().map(u->entityToDto(u)).collect(Collectors.toList());
		
		return userDtoList;
	}

	@Override
	public UserDto UpdateUser(String id, UserDto dto) {
		
		User u = repository.findById(id).orElseThrow(()-> new IdNotFoundException(id+" Not Found!"));
		
		u.setName(dto.getName());
		u.setEmail(dto.getEmail());
//		u.setCity(dto.getCity());
		u.setPassword(dto.getPassword());
		u.setPhone(dto.getPhone());
		u.setImage(dto.getImage());
		
		User saveedUser = repository.save(u);
		
		return entityToDto(saveedUser);
	}

	@Override
	public void DeleteUser(String id) {
		
		User u = repository.findById(id).orElseThrow(()-> new IdNotFoundException(id+" Not Found!"));
		
		repository.delete(u);
		System.out.println("User has been deleted!");
	}
	
	public User dtoToEntity(UserDto dto)
	{
		User u = new User();
		u.setId(dto.getId());
		u.setName(dto.getName());
		u.setEmail(dto.getEmail());
		u.setPassword(encoder.encode(dto.getPassword()));
//		u.setCity(dto.getCity());
		u.setPhone(dto.getPhone());
		u.setAddress(dto.getAddress());
		u.setImage(dto.getImage());
		
		return u;
	}
	
	public UserDto entityToDto(User u)
	{
		UserDto dto = new UserDto();
		dto.setId(u.getId());
		dto.setName(u.getName());
		dto.setEmail(u.getEmail());
		dto.setPassword(u.getPassword());
//		dto.setCity(u.getCity());
		dto.setPhone(u.getPhone());
		dto.setAddress(u.getAddress());
		dto.setRoles(u.getRoles());
		dto.setImage(u.getImage());
		
		return dto;
	}

	@Override
	public UserDto getUserByEmail(String email) 
	{
		User u = repository.findByEmail(email).orElseThrow(()-> new RuntimeException(email+" Not Found!"));
		
		return entityToDto(u);
	}

//	@Override
//	public List<UserDto> getUserByCity(String city) 
//	{
//		List<User> users = repository.findByCity(city).orElseThrow(()-> new RuntimeException(city+"Not Found!"));
//		
//		List<UserDto> userDtoList = users.stream().map(u->entityToDto(u)).collect(Collectors.toList());
//		
//		return userDtoList;
//	}

	@Override
	public List<UserDto> getUserByKeyword(String keyword) 
	{
		List<User> users = repository.findByNameContaining(keyword).orElseThrow(()-> new RuntimeException(keyword+"Not Found!"));
		
		List<UserDto> userDtoList = users.stream().map(u->entityToDto(u)).collect(Collectors.toList());
		
		return userDtoList;
	}

	

}
