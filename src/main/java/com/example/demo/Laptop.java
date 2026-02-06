package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop {
	
	private String name;
	private double price;
	private String brand;
	private String version;
	
	private Charger charger;
	
	
	public Laptop(Charger charger) {
		super();
		this.charger = charger;
	}

	public void displayDetails() {
		System.out.println("Laptop Name: " + name);
		System.out.println("Laptop Price: " + price);
		System.out.println("Laptop Brand: " + brand);
		System.out.println("Laptop Version: " + version);
		charger.displayDetails();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
	
 	
}
