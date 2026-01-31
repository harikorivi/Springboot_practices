package com.example.demo.controllers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.jpa.CurrencyRepository;
import com.example.demo.pojo.Currency;

@RestController
public class Currency_FindAll_Controller {

	@Autowired
	CurrencyRepository repo;

	@GetMapping("/currencies")
	public List<Currency> addCurrency() {
		List<Currency> currencies = new ArrayList<>();
		currencies = repo.findAll();
		if (currencies.size() > 0) {
			return currencies;
		}

		return null;
	}

}
