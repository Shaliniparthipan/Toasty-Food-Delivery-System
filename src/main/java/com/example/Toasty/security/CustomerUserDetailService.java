package com.example.Toasty.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

import com.example.Toasty.dao.UserRepo;
import com.example.Toasty.modalentity.User;

@Repository
public class CustomerUserDetailService implements UserDetailsService {
	@Autowired
	UserRepo p;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
	User u=p.findByName(username).orElseThrow(()->
	new UsernameNotFoundException ("user not found")
	);
	return org.springframework.security.core.userdetails.User
			.builder()
			.username(u.getName())
			.password(u.getPassword())
			.roles(u.getRole().name())
			.build();
   }
}
