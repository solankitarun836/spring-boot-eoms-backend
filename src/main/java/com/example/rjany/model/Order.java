package com.example.rjany.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "Orders")

@Table //defining class name as Table name
@Setter
@Getter
public class Order {

	@Column //defining id as primary key
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	
	@Column
   private String productName;
	@Column
    private int quantity;
	@Column
    private double price;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}

}
