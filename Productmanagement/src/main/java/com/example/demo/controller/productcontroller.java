package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.productentity;
import com.example.demo.repository.Productrepo;

@RestController

public class productcontroller {
@Autowired
private Productrepo repo;

@PostMapping("/addpro")
public String addproduct(@RequestBody productentity pro) {
	try {
		repo.save(pro);
		return "product added successfully";
	}catch(Exception e) {
		e.printStackTrace();	
	}
	return null;
}
}
