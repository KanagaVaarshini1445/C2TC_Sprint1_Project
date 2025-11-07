package com.tnsif.EmployeeService.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.EmployeeService.entity.EmployeeEntity;
import com.tnsif.EmployeeService.repository.EmployeeRepository;

import jakarta.persistence.NoResultException;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Get all employees
    public List<EmployeeEntity> listAll() {
        return repository.findAll();
    }

    // Save a new employee
    public void save(EmployeeEntity employee) {
        repository.save(employee);
    }

    // Get employee by ID
    public EmployeeEntity get(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoResultException("Employee not found with ID: " + id));
    }

    // Delete employee by ID
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoResultException("Employee not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    // Update employee details
    public void update(EmployeeEntity employee) {
        repository.save(employee);
    }
}
