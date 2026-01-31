package com.example.demo.controllers;

import java.math.BigDecimal;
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
public class Currency_Find_Controller {

	@Autowired
	CurrencyRepository repo;

	@GetMapping("/currencies/to/{valueto}/from/{valuefrom}")
	public Currency findCurrency(@PathVariable String valueto,@PathVariable String valuefrom) {
		Currency currency=null;
		Optional<Currency> optional = repo.findByValueToAndValueFrom(valueto,valuefrom);
		if (optional.isPresent()) {
			currency = optional.get();
		}
		return currency;
	}

}
