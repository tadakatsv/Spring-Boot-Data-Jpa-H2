package com.example.Spring_Boot_Data_Jpa_H2.repository;

import com.example.Spring_Boot_Data_Jpa_H2.entity.Employee;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Qualifier("EmployeeRepository")
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findFirstByOrderByIdDesc();

    Optional<List<Employee>> findByFirstName(String firstName);

    Optional<List<Employee>> findByLastName(String lastName);
}
