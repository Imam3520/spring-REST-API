package com.ImamKhan.ECommerce.Validators;

import com.ImamKhan.ECommerce.Dtos.UserDto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValid, UserDto> {

	@Override
	public boolean isValid(UserDto value, ConstraintValidatorContext context) {
		// TODO Auto-generated method stub
		return value.getPassword().equals(value.getConfirmPassword());
	}
	
	
	
}
