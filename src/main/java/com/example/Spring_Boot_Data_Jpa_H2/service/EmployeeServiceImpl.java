package com.example.Spring_Boot_Data_Jpa_H2.service;

import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoRequest;
import com.example.Spring_Boot_Data_Jpa_H2.dto.EmployeeDtoResponse;
import com.example.Spring_Boot_Data_Jpa_H2.entity.Employee;
import com.example.Spring_Boot_Data_Jpa_H2.mapper.EmployeeMapper;
import com.example.Spring_Boot_Data_Jpa_H2.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeMapper mapper;
    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeMapper mapper,
                               @Qualifier("EmployeeRepository")
                               EmployeeRepository repository){
        this.mapper=mapper;
        this.repository=repository;
    }


    @Override
    @Transactional
    public EmployeeDtoResponse create(EmployeeDtoRequest request) {
        try {
            Employee employee = repository.saveAndFlush(
                    mapper.dtoCreateToEntity(request));
            return EmployeeDtoResponse.builder()
                    .status(HttpStatus.OK.value())
                    .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                    .message(EmployeeDtoResponse.Message.SUCCESS_CREATE_MSG
                            .getMessage())
                    .employee(employee)
                    .build();
        } catch (RuntimeException e) {
            return EmployeeDtoResponse.builder()
                    .status(HttpStatus.NO_CONTENT.value())
                    .reasonPhrase(HttpStatus.NO_CONTENT.getReasonPhrase())
                    .message(EmployeeDtoResponse.Message.FAILURE_CREATE_MSG
                            .getMessage() + ". " + e.getMessage() + ".")
                    .build();
        }
    }


    @Override
    @Transactional
    public EmployeeDtoResponse getAll() {
        List<Employee> list = repository.findAll();
        return (!list.isEmpty())
                ? EmployeeDtoResponse.builder()
                .status(HttpStatus.OK.value())
                .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.SUCCESS_GET_LIST_MSG
                        .getMessage())
                .employeeList(list)
                .build()
                : EmployeeDtoResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_LIST_MSG
                        .getMessage())
                .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse getById(Long id) {
        Optional<Employee> optional = repository.findById(id);
        if (optional.isPresent()) {
            return EmployeeDtoResponse.builder()
                    .status(HttpStatus.OK.value())
                    .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                    .message(EmployeeDtoResponse.Message.SUCCESS_GET_BY_ID_MSG
                            .getMessage().formatted(id))
                    .employee(optional.get())
                    .build();
        } else
            return EmployeeDtoResponse.builder()
                    .status(HttpStatus.NOT_FOUND.value())
                    .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                    .message(EmployeeDtoResponse.Message.FAILURE_GET_BY_ID_MSG
                            .getMessage().formatted(id))
                    .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse findByFirstName(String firstName) {
        List<Employee> list = repository.findByFirstName(firstName)
                .orElse(Collections.emptyList());
        return (!list.isEmpty())
                ? EmployeeDtoResponse.builder()
                .status(HttpStatus.OK.value())
                .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.SUCCESS_GET_LIST_BY_FIRST_NAME_MSG
                        .getMessage())
                .employeeList(list)
                .build()
                : EmployeeDtoResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_LIST_MSG
                        .getMessage())
                .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse findByLastName(String lastName) {
        List<Employee> list = repository.findByLastName(lastName)
                .orElse(Collections.emptyList());
        return (!list.isEmpty())
                ? EmployeeDtoResponse.builder()
                .status(HttpStatus.OK.value())
                .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.SUCCESS_GET_LIST_BY_LAST_NAME_MSG
                        .getMessage())
                .employeeList(list)
                .build()
                : EmployeeDtoResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_LIST_MSG
                        .getMessage())
                .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse findFirstByOrderByIdDesc() {
        Employee employee = repository.findFirstByOrderByIdDesc()
                .orElse(null);
        return (employee != null)
                ? EmployeeDtoResponse.builder()
                .status(HttpStatus.OK.value())
                .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.SUCCESS_GET_LAST_RECORD_MSG
                        .getMessage())
                .employee(employee)
                .build()
                : EmployeeDtoResponse.builder()
                .status(HttpStatus.NO_CONTENT.value())
                .reasonPhrase(HttpStatus.NO_CONTENT.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_LAST_RECORD_MSG
                        .getMessage())
                .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse updateById(Long id, EmployeeDtoRequest request) {
        Optional<Employee> optional = repository.findById(id);
        if (optional.isPresent()) {
            Employee employeeToUpdate =
                    mapper.dtoUpdateToEntity(id, request,
                            optional.get());
            repository.saveAndFlush(employeeToUpdate);
        }
        Employee employee = repository.findById(id).orElse(null);
        return (employee != null)
                ? EmployeeDtoResponse.builder()
                .status(HttpStatus.OK.value())
                .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.SUCCESS_UPDATE_BY_ID_MSG
                        .getMessage().formatted(id))
                .employee(employee)
                .build()
                : EmployeeDtoResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_BY_ID_MSG
                        .getMessage().formatted(id))
                .build();
    }

    @Override
    @Transactional
    public EmployeeDtoResponse deleteById(Long id) {
        if (repository.findById(id).isPresent()) {
            repository.deleteById(id);
            return EmployeeDtoResponse.builder()
                    .status(HttpStatus.OK.value())
                    .reasonPhrase(HttpStatus.OK.getReasonPhrase())
                    .message(EmployeeDtoResponse.Message.SUCCESS_DELETE_BY_ID_MSG
                            .getMessage().formatted(id))
                    .build();
        }
        return EmployeeDtoResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .reasonPhrase(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(EmployeeDtoResponse.Message.FAILURE_GET_BY_ID_MSG
                        .getMessage().formatted(id))
                .build();
    }
}
