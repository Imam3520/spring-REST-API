package com.ImamKhan.ECommerce.Projection;

import org.springframework.data.rest.core.config.Projection;

import com.ImamKhan.ECommerce.Entity.Address;

@Projection(types = Address.class)
public interface AddressProjection {
	
	String getCity();
	String getState();
	
}
