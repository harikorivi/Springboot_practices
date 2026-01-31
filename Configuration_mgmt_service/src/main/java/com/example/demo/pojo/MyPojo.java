package com.example.demo.pojo;

public class MyPojo {
	
	private String name;
	private int locationCode;
	
	public MyPojo(String name, int locationCode) {
		super();
		this.name = name;
		this.locationCode = locationCode;
	}

	public MyPojo() {
		// TODO Auto-generated constructor stub
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(int locationCode) {
		this.locationCode = locationCode;
	}
	
	

}
