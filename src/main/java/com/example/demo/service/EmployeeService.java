package com.example.demo.service;

import com.example.demo.dto.EmployeeRequestDto;
import com.example.demo.dto.EmployeeResponseDto;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    public EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto) {

        // convert request dto -> entity

        Employee employee = new Employee();

        employee.setName(employeeRequestDto.getName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setPassword(employeeRequestDto.getPassword());
        employee.setMobileNo(employeeRequestDto.getMobileNo());

        Employee employee1 = employeeRepository.save(employee);

        // convert entity -> response dto

        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();

        employeeResponseDto.setName(employee1.getName());
        employeeResponseDto.setMobileNo(employee1.getMobileNo());

        return employeeResponseDto;



    }
}
