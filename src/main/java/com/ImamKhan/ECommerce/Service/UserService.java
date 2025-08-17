package com.ImamKhan.ECommerce.Service;

import java.util.List;

import com.ImamKhan.ECommerce.Dtos.UserDto;

public interface UserService {
	
	UserDto createUser(UserDto dto);
	
	UserDto getUserById(String id);
	
	List<UserDto> getAllUsers();
	
	UserDto UpdateUser(String id, UserDto dto);
	
	void DeleteUser(String id);
	
	UserDto getUserByEmail(String email);
	
//	List<UserDto> getUserByCity(String city);
	
	List<UserDto> getUserByKeyword(String keyword);

}
