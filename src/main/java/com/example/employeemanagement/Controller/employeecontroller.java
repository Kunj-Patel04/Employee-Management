package com.example.employeemanagement.Controller;

import com.example.employeemanagement.Model.Employee;
import com.example.employeemanagement.Service.employeeservice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
@CrossOrigin(origins = "*")
public class employeecontroller {

    employeeservice empservice;
    public employeecontroller(employeeservice empservice) {
        this.empservice = empservice;
    }

    @PostMapping()
    public Employee add(@RequestBody Employee emp){
        empservice.addemp(emp);
        return emp;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        return empservice.delemp(id);
    }

    @GetMapping("/show")
    public List<Employee> showEmployees(){
        return empservice.getAll();
    }

    @PatchMapping("/{id}")
    public String UpdateEmp(@PathVariable int id,@RequestBody Employee employee){
        return empservice.update(id,employee);
    }

    @GetMapping("/search")
    public List<Employee> SearchEmp(@RequestParam String name){
        return empservice.search(name);
    }


}
