package com.privatedrive.EmployeeManagementSystem.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.privatedrive.EmployeeManagementSystem.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<List<Employee>> findByDepartment(String department);
    Optional<List<Employee>> findBySalary(double salary);
}
