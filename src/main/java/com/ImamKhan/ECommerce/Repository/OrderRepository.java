package com.ImamKhan.ECommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ImamKhan.ECommerce.Entity.Orders;

@RepositoryRestResource(path = "order")
public interface OrderRepository extends JpaRepository<Orders, String> {

}
