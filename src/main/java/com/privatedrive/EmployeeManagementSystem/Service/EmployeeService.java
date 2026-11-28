package com.privatedrive.EmployeeManagementSystem.Service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.privatedrive.EmployeeManagementSystem.Entity.Employee;
import com.privatedrive.EmployeeManagementSystem.Repository.EmployeeRepository;

@Service 
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
          this.employeeRepository = employeeRepository;
    }

    public Employee createEmployeeService(Employee employee){
        return employeeRepository.save(employee);
    }


    public List<Employee> getEmployeeService(){
        return employeeRepository.findAll();

    }


    public Employee getEmployeeByIdService(Long id){
          Optional<Employee> employee = employeeRepository.findById(id);
          if(employee.isPresent())
            return employee.get();
        else
            throw new RuntimeException("Employee not found with id: " + id);
    }


    public Employee updateEmployeeByIdService(Long id, Employee employee){
        Optional<Employee> emp = employeeRepository.findById(id);
        if(emp.isPresent()){
            Employee existingEmp = emp.get();
            existingEmp.setName(employee.getName());
            existingEmp.setEmail(employee.getEmail());
            existingEmp.setDepartment(employee.getDepartment());
            existingEmp.setSalary(employee.getSalary());
            existingEmp.setDesignation(employee.getDesignation());

            return employeeRepository.save(existingEmp);
        }

        else
            throw new RuntimeException("Employee not found with id :" + id);
    }


    public void deleteEmployeeService(Long id){

        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isPresent()){
            employeeRepository.deleteById(id);
        }

        else
            throw new RuntimeException("Employee not found with id: " + id);

    }


    public List<Employee> getDepartmentService(String department){

        Optional<List<Employee>> employee = employeeRepository.findByDepartment(department);
        if(employee.isPresent()){
            List<Employee> emp = employee.get();
            return emp;
    }
        else
            throw new RuntimeException("Employee not found with department: "+ department)

    }


    public List<Employee> getEmployeeBySalaryService(double salary){

        Optional<List<Employee>> emp = employeeRepository.findBySalary(salary);
        if(emp.isPresent()){
            List<Employee> employee = emp.get();

            return employee;
        }

        else
            throw new RuntimeException("Employee not found with Salary:" + salary);

    }

}
