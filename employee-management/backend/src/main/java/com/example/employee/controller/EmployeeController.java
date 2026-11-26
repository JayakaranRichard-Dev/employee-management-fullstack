package com.example.employee.controller;


import com.example.employee.dto.EmployeeDto;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeDto> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public  EmployeeDto saveEmployees(@Valid @RequestBody EmployeeDto employeeDto){
        return employeeService.saveEmployees(employeeDto);
    }

    @GetMapping("/{id}")
    public EmployeeDto getEmployeeById(@PathVariable  Long id){
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeDto updateEmployees(@Valid @PathVariable Long id, @RequestBody EmployeeDto employeeDto){
        return employeeService.updateEmployees(id,employeeDto);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return "Successfully Deleted: " + id;
    }

    @GetMapping("/search")
    public List<EmployeeDto> searchByName(@RequestParam String name ){
        return employeeService.searchByName(name);

    }
}

