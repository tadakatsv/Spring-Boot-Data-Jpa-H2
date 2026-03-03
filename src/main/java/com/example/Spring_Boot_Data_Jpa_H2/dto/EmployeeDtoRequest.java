package com.example.Spring_Boot_Data_Jpa_H2.dto;

public record EmployeeDtoRequest (
        Long id,
        String firstName,
        String lastName,
        String position,
        String phone
){
}
