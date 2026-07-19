package com.example.Toasty.dao;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Toasty.modalentity.*;

public interface UserRepo extends JpaRepository <User,Integer> {
	Optional<User>findByName(String name);

}
