package com.example.demo.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.pojo.Currency;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Integer> {

}

