package com.example.Spring_Boot_Data_Jpa_H2.service;

import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoRequest;
import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoResponse;
import org.springframework.stereotype.Service;

public interface EmployeeService {
    EmployeeDtoResponse create(EmployeeDtoRequest request);

    EmployeeDtoResponse getAll();

    EmployeeDtoResponse getById(Long id);

    EmployeeDtoResponse findByFirstName(String firstName);

    EmployeeDtoResponse findByLastName(String lastName);

    EmployeeDtoResponse findFirstByOrderByIdDesc();

    EmployeeDtoResponse updateById(Long id, EmployeeDtoRequest request);

    EmployeeDtoResponse deleteById(Long id);
}
