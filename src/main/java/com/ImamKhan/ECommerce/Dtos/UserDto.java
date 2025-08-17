package com.ImamKhan.ECommerce.Dtos;

import java.util.HashSet;
import java.util.Set;

import com.ImamKhan.ECommerce.Entity.Address;
import com.ImamKhan.ECommerce.Entity.Roles;
import com.ImamKhan.ECommerce.Validators.PasswordValid;
import com.ImamKhan.ECommerce.Validators.ValidCity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@PasswordValid
public class UserDto {
	
	private String id;
	
	@NotNull(message = "Username cannot be null")
	@NotBlank(message = "Enter Name")
	private String name;
	
	@Size(min = 5, max = 30, message = "email should be between 5-30 chars")
	@Email(message = "Enter valid email")
	private String email;
	private String password;
	private String confirmPassword;
	
	@Min(value = 14)
	@Max(value = 100)
	private int age;
	
//	@ValidCity
//	private String city;
	private long phone;
	private Address address;
	
	private Set<Roles> roles = new HashSet<Roles>();
	
	private String image;

}
