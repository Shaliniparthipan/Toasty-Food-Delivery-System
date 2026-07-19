package com.example.Toasty.modalentity;

import jakarta.persistence.*;

import jakarta.persistence.EnumType;
import jakarta.persistence.GenerationType;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	@Column(unique=true)
	String name;
	String email;
	String password;
	String phno;
	String address;
	@Enumerated(EnumType.STRING)
	Roll role;
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(String name, String email, String password, String phno, String address, Roll role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phno = phno;
		this.address = address;
		this.role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPhno() {
		return phno;
	}
	public void setPhno(String phno) {
		this.phno = phno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Roll getRole() {
		return role;
	}
	public void setRole(Roll role) {
		this.role = role;
	}
	

}
