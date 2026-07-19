package com.example.Toasty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.example.Toasty.dao.FoodOrderRepo;
import com.example.Toasty.modalentity.FoodOrder;
import com.example.Toasty.modalentity.orderstatus;

@RestController
@RequestMapping("/delivery")
public class DeliverypartnerController {
	@Autowired
	FoodOrderRepo or;
	
	@GetMapping("/orders/{partnerid}")
	public List<FoodOrder> myorders (@PathVariable int partnerid)
	{
		return or.findByDeliverypartnerId(partnerid);
	}
@PutMapping("/status/{orderid}")
public FoodOrder updatests (@PathVariable int orderid)
{
	FoodOrder order=or.findById(orderid).get();
	order.setStatus(orderstatus.DELIVERD);	
	return or.save(order);
}
}
