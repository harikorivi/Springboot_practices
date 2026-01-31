package com.example.demo.jpa;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.pojo.Currency;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Integer> {

	@Query("select o from com.example.demo.pojo.Currency o where o.valueTo=:valueTo and o.valueFrom=:valueFrom")
	Optional<Currency> findByValueToAndValueFrom(@Param(value="valueTo") String valueTo,@Param(value="valueFrom") String valueFrom);
	
	
}

