package com.firstspringapp.demo.simple_springapp;

import com.firstspringapp.demo.simple_springapp.model.Address;
import com.firstspringapp.demo.simple_springapp.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleSpringappApplication {

	public static void main(String[] args) {
		System.out.println("Hello World");

		SpringApplication.run(SimpleSpringappApplication.class, args);

//		Employee emp = new Employee();
//		emp.empId = 2779139;
//		emp.name = "Rishav";
//		emp.email = "das.rishav4@tcs.com";
//		Address address = new Address();
//		address.doorno = 234;
//		address.streetname = "Park Street";
//		address.city = "Kolkata";
//
//		emp.address = address;

		Employee employee = new Employee();
		employee.setEmpId(2779139);
		employee.setEmail("rishavdas27602@gmail.com");
		employee.setName("Rishav Das");
		employee.setAddress(new Address());
//
		Employee employee1 = new Employee(9002902, "Ayush", "ayush27@gmail.com", new Address());

	}

}
