package com.demoECommerce.Amazon.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
public class Role {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long role_id;
	@Column(nullable = false,unique = true,length = 50)
	private String name;
	
	@OneToMany(mappedBy = "role")
	private List<User> users=new ArrayList<>();

	public long getRole_id() {
		return role_id;
	}

	public void setRole_id(long role_id) {
		this.role_id = role_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	public Role() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Role(long role_id, String name, List<User> users) {
		super();
		this.role_id = role_id;
		this.name = name;
		this.users = users;
	}

	@Override
	public String toString() {
		return "Role [role_id=" + role_id + ", name=" + name + ", users=" + users + "]";
	}
	
	

}
