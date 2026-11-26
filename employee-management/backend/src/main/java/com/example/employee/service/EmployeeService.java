package com.example.employee.service;

import com.example.employee.Exception.ResourceNotFoundException;
import com.example.employee.dto.EmployeeDto;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeService {

    private  final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

//conversion for response
    private EmployeeDto convertDto(Employee employee){
        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());
        return dto;
    }
//conversion for incoming req

    private Employee convertEntity(EmployeeDto employeeDto){
        Employee employee = new Employee();
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setDepartment(employeeDto.getDepartment());
        employee.setSalary(employeeDto.getSalary());
        return employee;
    }


    public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll() .stream()
                .map(this::convertDto)
                .toList();

    }

    public EmployeeDto saveEmployees(EmployeeDto employeeDto) {
        Employee employee = convertEntity(employeeDto);
        Employee savedDetail =  employeeRepository.save(employee);
        return convertDto(savedDetail);
    }

    public EmployeeDto getEmployeeById(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found: " + id));
        return convertDto(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public EmployeeDto updateEmployees(Long id, EmployeeDto updateEmployeeDto){
       Employee existing = employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee Not Found with :" + id));

       existing.setName(updateEmployeeDto.getName());
       existing.setEmail(updateEmployeeDto.getEmail());
       existing.setDepartment(updateEmployeeDto.getDepartment());
       existing.setSalary(updateEmployeeDto.getSalary());

       Employee updatedEmployee = employeeRepository.save(existing);
       EmployeeDto updatedDto = convertDto(updatedEmployee);
       return updatedDto;
    }

    public List<EmployeeDto> searchByName(String name){
        return employeeRepository.searchByName(name)
                .stream()
                .map(this::convertDto)
                .toList();
    }

    }

