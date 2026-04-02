package com.example.demo.controller;

import com.example.demo.dto.EmployeeRequestDto;
import com.example.demo.dto.EmployeeResponseDto;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

// Rest Api .....

// controller ->  method return -> html page :
// RestController -> method return -> json format :

/*
{
    id:1,
    name:jatin,
    age:12
}

* */


@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/saveEmployee")
    public EmployeeResponseDto saveEmp(@RequestBody EmployeeRequestDto employeeRequestDto){
        return employeeService.saveEmployee(employeeRequestDto);
    }

}
