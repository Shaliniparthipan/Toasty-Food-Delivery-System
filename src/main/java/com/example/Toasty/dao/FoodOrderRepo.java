package com.example.Toasty.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Toasty.modalentity.FoodOrder;


public interface FoodOrderRepo extends JpaRepository <FoodOrder,Integer>{
	List<FoodOrder>findByDeliverypartnerId(int partnerid);

}
