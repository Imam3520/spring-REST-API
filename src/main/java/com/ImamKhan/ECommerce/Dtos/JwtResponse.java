package com.ImamKhan.ECommerce.Dtos;

import lombok.Data;

@Data
public class JwtResponse 
{
	
	private String token;
	private UserDto dto;

}
