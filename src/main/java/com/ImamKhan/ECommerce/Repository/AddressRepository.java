package com.ImamKhan.ECommerce.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ImamKhan.ECommerce.Entity.Address;
import com.ImamKhan.ECommerce.Projection.AddressProjection;

@RepositoryRestResource(path = "address", excerptProjection = AddressProjection.class)
public interface AddressRepository extends JpaRepository<Address, Integer> {
	
	List<Address> findByCity(String city);

}
