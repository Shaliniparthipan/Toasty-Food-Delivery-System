package com.example.Toasty.modalentity;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;

@Entity
public class FoodItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String foodname;
	int price;
	@ManyToOne
	Restaurent rest;
	public FoodItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FoodItem(String foodname, int price) {
		super();
		this.foodname = foodname;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFoodname() {
		return foodname;
	}
	public void setFoodname(String foodname) {
		this.foodname = foodname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Restaurent getRest() {
	    return rest;
	}

	public void setRest(Restaurent rest) {
	    this.rest = rest;
	}	
	
	

}
