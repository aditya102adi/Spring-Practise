package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PractiseProjectApplication {

	public static void main(String[] args) {
		ApplicationContext ioc = SpringApplication.run(PractiseProjectApplication.class, args);
		
		Laptop laptop = ioc.getBean(Laptop.class);
		Charger charger = ioc.getBean(Charger.class);
		
		charger.setName("MI");
		charger.setWatt("95");
		
		laptop.setBrand("ASUS");
		laptop.setName("VivoBook 14");
		laptop.setPrice(4500.0);
		laptop.setVersion("V.15.8");
		
		
		laptop.displayDetails();
	}

}
