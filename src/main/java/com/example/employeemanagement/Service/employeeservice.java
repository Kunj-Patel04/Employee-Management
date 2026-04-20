package com.example.employeemanagement.Service;

import com.example.employeemanagement.Model.Employee;
import com.example.employeemanagement.Repository.employeerepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static ch.qos.logback.core.joran.spi.ConsoleTarget.findByName;

@Service
public class employeeservice {

    private final employeerepository repository;

    public employeeservice(employeerepository repository) {
        this.repository = repository;

    }

    public void addemp(Employee emp) {
        repository.save(emp);
    }

    public String delemp(int id){
        if(repository.existsById(id)) {
            repository.deleteById(id);
            return "Employee deleted";
        }
        else{
            return "Employee does not exists";
        }
    }


    public List<Employee> getAll(){
            return repository.findAll();
    }


    public String update(int id,Employee employee){
        if (repository.existsById(id)){
                Employee e = repository.findById(id).orElseThrow(()->new RuntimeException("Error employee"));

            e.setName(employee.getName());
            e.setEmail(employee.getEmail());
            e.setSalary(employee.getSalary());
            e.setDepartment(employee.getDepartment());

            repository.save(e);
            return "Employee Updated...";

        }
        else{
            return "Employee not found...";
        }
    }


    public List<Employee> search(String name){      // search any employe by its name
        return repository.findByName(name);
    }



}
