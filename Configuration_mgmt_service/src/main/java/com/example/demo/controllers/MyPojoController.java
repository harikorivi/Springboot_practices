package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.MyConfiguration;
import com.example.demo.pojo.MyPojo;

@RestController
public class MyPojoController {

	@GetMapping("/dummy")
	public MyPojo getDummy() {
		return new MyPojo("dummy", 1);
	}

	@Autowired
	MyConfiguration config;

	@GetMapping("/values")
	public MyPojo getValues() {
		return new MyPojo(config.getCompName(), config.getPincode());
	}

}
