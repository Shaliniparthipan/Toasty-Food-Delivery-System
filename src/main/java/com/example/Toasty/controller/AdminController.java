package com.example.Toasty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.Toasty.modalentity.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.Toasty.dao.FoodItemRepo;
import com.example.Toasty.dao.FoodOrderRepo;
import com.example.Toasty.dao.RestaurentRepo;
import com.example.Toasty.dao.UserRepo;
import com.example.Toasty.modalentity.FoodItem;
import com.example.Toasty.modalentity.FoodOrder;
import com.example.Toasty.modalentity.Restaurent;
import com.example.Toasty.modalentity.orderstatus;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	UserRepo ur;
	@Autowired
	RestaurentRepo rr;
	@Autowired
	FoodItemRepo fi;
	@Autowired
	FoodOrderRepo fo;
	
	//Add restaurant
	@PostMapping("/addrest")
	public Restaurent get1(@RequestBody Restaurent r)
	{
		return rr.save(r);
	}
	@PostMapping("/addfood")
	public FoodItem get2(@RequestBody FoodItem f1)
	{
		return fi.save(f1);
	}
	@PutMapping("/assign/{orderid}/{partnerid}")
	public FoodOrder get3(@PathVariable int orderid, @PathVariable int partnerid)
	{
		FoodOrder order=fo.findById(orderid).get();
		User partner = ur.findById(partnerid).get();
		
		order.setDeliverypartner(partner);
		order.setStatus(orderstatus.OUT_OF_DELIVERY);
		
		return fo.save(order);
	}

}
