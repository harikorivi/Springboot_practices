package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.jpa.CurrencyRepository;
import com.example.demo.pojo.Currency;

@RestController
public class Currency_Add_Controller {

	@Autowired
	CurrencyRepository repo;

	@PostMapping("/currencies")
	public Currency addCurrency(@RequestBody Currency currency) {

		return repo.save(currency);

	}

}
