package com.ImamKhan.ECommerce.Validators;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordValidator.class)
@Target(ElementType.TYPE)
public @interface PasswordValid {
	
	String message() default "Password and ConfirmPassword Should be Same.";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

}
