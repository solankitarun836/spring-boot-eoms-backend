package com.example.rjany.model;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity //mark class as entity
@Table //defining class name as Table name
@Setter
@Getter
public class Student {
	
	@Column //defining id as primary key
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column 
	private String name;
	
	@Column
	private String password;
	
	@Column
	private String email;
	
	@Column
	private String role;
	
	
	public String getRole() {
	    return role;
	}

	public void setRole(String role) {
	    this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
	

}
