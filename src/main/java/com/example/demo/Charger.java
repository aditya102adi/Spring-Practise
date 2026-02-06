package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Charger {
	
	private String name;
	private String watt;
	
	public Charger() {
		// TODO Auto-generated constructor stub
	}
	
	public void displayDetails() {
		System.out.println("Charger Name: " + name);
		System.out.println("Charger Watt: " + watt);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getWatt() {
		return watt;
	}

	public void setWatt(String watt) {
		this.watt = watt;
	}
	
	
	
}
