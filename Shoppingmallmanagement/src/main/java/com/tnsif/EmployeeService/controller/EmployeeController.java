package com.tnsif.EmployeeService.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.EmployeeService.entity.EmployeeEntity;
import com.tnsif.EmployeeService.service.EmployeeService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Get all employees
    @GetMapping
    public List<EmployeeEntity> list() {
        return service.listAll();
    }

    // Add a new employee
    @PostMapping
    public void add(@RequestBody EmployeeEntity employee) {
        service.save(employee);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeEntity> get(@PathVariable Integer id) {
        try {
            EmployeeEntity employee = service.get(id);
            return new ResponseEntity<>(employee, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete employee by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    // Update employee details
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeEntity> update(@PathVariable Integer id, @RequestBody EmployeeEntity updatedEmployee) {
        try {
            EmployeeEntity exist = service.get(id);
            exist.setEmpName(updatedEmployee.getEmpName());
            exist.setDepartment(updatedEmployee.getDepartment());
            exist.setDesignation(updatedEmployee.getDesignation());
            exist.setEmail(updatedEmployee.getEmail());
            exist.setPhone(updatedEmployee.getPhone());
            exist.setSalary(updatedEmployee.getSalary());

            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
