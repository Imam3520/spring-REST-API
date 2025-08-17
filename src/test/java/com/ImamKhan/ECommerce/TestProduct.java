package com.ImamKhan.ECommerce;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ImamKhan.ECommerce.Entity.Product;
import com.ImamKhan.ECommerce.Repository.ProductRepository;

@SpringBootTest
public class TestProduct {
	
	@Autowired
	ProductRepository productRepository;
	
	@Test
	public void testCreateProduct()
	{
		Product p = new Product();
		p.setName("Test Product");
		p.setDescription("Test Description");
		p.setPrice(10000);
		
		Product savedProduct = productRepository.save(p);
		
		assertTrue(productRepository.existsById(savedProduct.getId()));
		
	}
	
	@Test
	public void testAllProduct()
	{
		List<Product> allProduct = productRepository.findAll();
		assertTrue(allProduct.size()>0);
	}
	
	@Test
	public void testDeleteProduct()
	{
		Product p = new Product();
		p.setName("Test Product");
		p.setDescription("Test Description");
		p.setPrice(20000);
		
		Product savedProduct = productRepository.save(p);
		
		productRepository.deleteById(savedProduct.getId());
		
		assertFalse(productRepository.existsById(savedProduct.getId()));
	}

}
