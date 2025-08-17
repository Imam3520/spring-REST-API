package com.ImamKhan.ECommerce.Entity;


import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class Orders {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	@CreationTimestamp
	private LocalDateTime date;
	@ManyToMany(mappedBy = "order")
	private List<Product> products;

}
