package com.example.Toasty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.Toasty.dao.FoodItemRepo;
import com.example.Toasty.dao.FoodOrderRepo;
import com.example.Toasty.dao.UserRepo;
import com.example.Toasty.modalentity.FoodItem;
import com.example.Toasty.modalentity.FoodOrder;
import com.example.Toasty.modalentity.orderstatus;

import java.util.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	@Autowired
	FoodItemRepo fi1;
	@Autowired
	FoodOrderRepo fo1;
	@Autowired
	UserRepo ur1;
	
	@GetMapping("/menu")
	public List<FoodItem>showmenu()
	{
		return fi1.findAll();
	}
	@PostMapping("/order/{customerid}")
	public FoodOrder placeorder(@PathVariable int customerid,@RequestBody List<Integer> foodids)
	{
		FoodOrder order =new FoodOrder();
				order.setCustomer(ur1.findById(customerid).get());
				order.setItems(fi1.findAllById(foodids));
				order.setStatus(orderstatus.PLACED);
				return fo1.save(order);
				
	}

}
