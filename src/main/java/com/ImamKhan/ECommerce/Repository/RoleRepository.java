package com.ImamKhan.ECommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ImamKhan.ECommerce.Entity.Roles;

public interface RoleRepository extends JpaRepository<Roles, Integer> {
	
	

}
