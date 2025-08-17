package com.ImamKhan.ECommerce.Entity;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
//import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
//@Table(name = "UserDetails")
public class User implements UserDetails {
	
	@Id
	private String id;
	private String name;
	
	@Column(name="useremail", unique = true)
	private String email;
	private String password;
//	private String city;
	private long phone;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JsonManagedReference
	private Address address;
	
	@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
	private Set<Roles> roles = new HashSet<Roles>();
	
	private String image;
	
	
	
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() 
	{
		return this.roles.stream().map(r->
		new SimpleGrantedAuthority(r.getRoleName())).collect(Collectors.toList());
	}
	
	@Override
	public String getUsername() 
	{
		// TODO Auto-generated method stub
		return this.email;
	}
	
	@Override
	public String getPassword()
	{
		return this.password;
	}
	
	@Override
	public boolean isAccountNonExpired() 
	{
		// TODO Auto-generated method stub
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() 
	{
		// TODO Auto-generated method stub
		return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() 
	{
		// TODO Auto-generated method stub
		return true;
	}
	
	@Override
	public boolean isEnabled() 
	{
		// TODO Auto-generated method stub
		return true;
	}
	
}
