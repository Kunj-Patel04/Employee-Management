package com.example.employeemanagement.Repository;

import com.example.employeemanagement.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface employeerepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByName(String name);
}
