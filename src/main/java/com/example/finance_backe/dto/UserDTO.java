package com.example.finance_backe.dto;

import com.example.finance_backe.model.Role;

public class UserDTO {
	private String name;
	private String email;
	private Role role;
	
	public UserDTO() {
		
	}
	
	public UserDTO(String name, String email, Role role) {
		this.name=name;
		this.email=email;
		this.role=role;
	}
	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getEmail() {
return email;
}
	
	public void setEmail(String email) {
		this.email=email;
	}
	
	
	public Role getRole() {
		return role;
	}
	
	
	public void setRole(Role role) {
		this.role=role;
	}
	
}
