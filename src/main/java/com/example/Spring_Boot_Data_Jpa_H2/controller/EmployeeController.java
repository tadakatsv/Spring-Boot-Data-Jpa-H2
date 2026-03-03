package com.example.Spring_Boot_Data_Jpa_H2.controller;

import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoRequest;
import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoResponse;
import com.example.Spring_Boot_Data_Jpa_H2.service.EmployeeService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDtoResponse> createEmployee(
            @RequestBody EmployeeDtoRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<EmployeeDtoResponse> getAllEmployees() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> getEmployeeById(
            @PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getById(id));
    }

    // Отримання даних за firstName.
    // Record(s) exist(s):
    // GET http://localhost:8080/api/v1/employees/by-first-name?firstName=Alice
    // GET http://localhost:8080/api/v1/employees/by-first-name?firstName=John
    // Record(s) does/do not exist:
    // GET http://localhost:8080/api/v1/employees/by-first-name?firstName=Mary
    // GET http://localhost:8080/api/v1/employees/by-first-name?firstName=Sam
    @GetMapping("/by-first-name")
    public ResponseEntity<EmployeeDtoResponse> getByFirstName(
            @RequestParam("firstName") final String firstName) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findByFirstName(firstName));
    }

    // Отримання даних за lastName.
    // Record(s) exist(s):
    // GET http://localhost:8080/api/v1/employees/by-last-name?lastName=Man
    // GET http://localhost:8080/api/v1/employees/by-last-name?lastName=Sunny
    // Record(s) does/do not exist:
    // GET http://localhost:8080/api/v1/employees/by-last-name?lastName=Debian
    // GET http://localhost:8080/api/v1/employees/by-last-name?lastName=Barton
    @GetMapping("/by-last-name")
    public ResponseEntity<EmployeeDtoResponse> getByLastName(
            @RequestParam("lastName") final String lastName) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findByLastName(lastName));
    }

    // Отримання останього запису.
    // GET http://localhost:8080/api/v1/employees/last-record
    @GetMapping("/last-record")
    public ResponseEntity<EmployeeDtoResponse> getLastEmployeeRecord() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findFirstByOrderByIdDesc());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> updateEmployeeById(
            @PathVariable("id") Long id,
            @RequestBody EmployeeDtoRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.updateById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> deleteEmployeeById(
            @PathVariable(value = "id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.deleteById(id));
    }
}