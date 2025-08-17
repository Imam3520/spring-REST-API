package com.ImamKhan.ECommerce.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String city;
	private String state;
	private int pincode;
	@OneToOne(mappedBy = "address")
	@JsonBackReference
	private User user;
	
	 @Override
	    public String toString() {
	        return "Address{ id=" + id + ", city='" + city + "', state='" + state +
	               "', pincode=" + pincode + " }";
	    }

}
