package com.ImamKhan.ECommerce.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ImamKhan.ECommerce.Entity.User;

public interface UserRepository extends JpaRepository<User, String> {
	
	Optional<User> findByEmail(String email);
//	Optional<List<User>> findByCity(String city);
	Optional<List<User>> findByNameContaining(String keyword);

}
