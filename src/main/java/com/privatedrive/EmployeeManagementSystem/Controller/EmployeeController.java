package com.privatedrive.EmployeeManagementSystem.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.privatedrive.EmployeeManagementSystem.Entity.Employee;
import com.privatedrive.EmployeeManagementSystem.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @PostMapping("")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee output = this.employeeService.createEmployeeService(employee);

        return ResponseEntity.status(201).body(output);
    }
    

    @GetMapping("")
    public ResponseEntity<List<Employee>> getEmployee(){
        List<Employee> output = this.employeeService.getEmployeeService();

        return ResponseEntity.ok(output);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        Employee output = this.employeeService.getEmployeeByIdService(id);

        return ResponseEntity.ok(output);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){

        Employee output = this.employeeService.updateEmployeeByIdService(id, employee);

        return ResponseEntity.ok(output);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){

        this.employeeService.deleteEmployeeService(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department")
    public ResponseEntity<List<Employee>> getDepartment(@RequestParam String department){

        List<Employee> output = this.employeeService.getDepartmentService(department);

        return ResponseEntity.ok(output);
    }

    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getEmployeeBySalary(@RequestParam double salary){

        List<Employee> output = this.employeeService.getEmployeeBySalaryService(salary);

        return ResponseEntity.ok(output);
    }
}



