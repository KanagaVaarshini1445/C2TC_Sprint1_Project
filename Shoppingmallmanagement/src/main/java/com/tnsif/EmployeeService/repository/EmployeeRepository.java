package com.tnsif.EmployeeService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.EmployeeService.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {
}
