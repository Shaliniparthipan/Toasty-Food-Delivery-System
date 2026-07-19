package com.example.Toasty.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Toasty.modalentity.FoodItem;


public interface FoodItemRepo extends JpaRepository <FoodItem,Integer> {

}
