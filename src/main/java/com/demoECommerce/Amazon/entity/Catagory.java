package com.demoECommerce.Amazon.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity

public class Catagory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long catagory_id;
	@Column(nullable = false)
	private String name;
	@Column(columnDefinition="TEXT")
	private String description;
	
	private String imageUrl;
	
	@OneToMany(mappedBy = "catagory")
	private List<Product> products=new ArrayList<>();

	public long getCatagory_id() {
		return catagory_id;
	}

	public void setCatagory_id(long catagory_id) {
		this.catagory_id = catagory_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	public Catagory() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Catagory(long catagory_id, String name, String description, String imageUrl, List<Product> products) {
		super();
		this.catagory_id = catagory_id;
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
		this.products = products;
	}

	@Override
	public String toString() {
		return "Catagory [catagory_id=" + catagory_id + ", name=" + name + ", description=" + description
				+ ", imageUrl=" + imageUrl + ", products=" + products + "]";
	}
	
	

	
	
	
	
	

}
