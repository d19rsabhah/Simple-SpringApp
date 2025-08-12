package com.firstspringapp.demo.simple_springapp.controller;

import com.firstspringapp.demo.simple_springapp.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample/login")
public class SampleController {
    // Write the Apis
    @Autowired
    private Employee employee;

    @GetMapping("/getEmployee")
    public Employee getEmployeeData(){
        employee.setEmpId(2779139);
        employee.setName("Rishav Das");
        employee.setEmail("2779139@tcs.com");
        employee.getAddress().setDoorno(123);
        employee.getAddress().setCity("Kolkata");
        employee.getAddress().setStreetname("Park street");

        return employee;

    }
    @GetMapping("/getsample")
    public String sampleApi(){
        return "Our first GET API";
    }

    @GetMapping("/getsample2")
    public String sampleApi2(){
        return "Our Second GET API";
    }
}
