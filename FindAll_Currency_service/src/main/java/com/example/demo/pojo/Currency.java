package com.example.demo.pojo;

import java.math.BigDecimal;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name = "mycurrency")
public class Currency {

	@Id
	private int id;

	private String valueTo;// value_to
	private String valueFrom;
	private BigDecimal conversionMultiple;

	public Currency() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getValueTo() {
		return valueTo;
	}

	public void setValueTo(String valueTo) {
		this.valueTo = valueTo;
	}

	public String getValueFrom() {
		return valueFrom;
	}

	public void setValueFrom(String valueFrom) {
		this.valueFrom = valueFrom;
	}

	public BigDecimal getConversionMultiple() {
		return conversionMultiple;
	}

	public void setConversionMultiple(BigDecimal conversionMultiple) {
		this.conversionMultiple = conversionMultiple;
	}

	@Override
	public String toString() {
		return "Currency [id=" + id + ", valueTo=" + valueTo + ", valueFrom=" + valueFrom + ", conversionMultiple="
				+ conversionMultiple + "]";
	}

}
