package com.example.Toasty.controller;
import com.example.Toasty.modalentity.*;
import com.example.Toasty.dao.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	UserRepo r1;
	@PostMapping("/register")
	public User reg(@RequestBody User u)
	{
		return r1.save(u);
	}
	
	
	

}
