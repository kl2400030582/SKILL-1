
package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Employee;
import com.klu.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
  @Autowired
  private EmployeeService employeeService;
  
  @PostMapping("/saveEmp/{dept_id}")
  public ResponseEntity<Employee> saveEmployee(@RequestBody Employee e,@PathVariable Long dept_id){
    return new ResponseEntity<>(employeeService.saveEmp(e, dept_id),HttpStatus.CREATED);
  }
  
  @GetMapping("/getAllEmp")
  public ResponseEntity<List<Employee>> getAllEmp(){
    return ResponseEntity.ok(employeeService.getAllEmployees());
  }
  
  @GetMapping("/getEmp/{emp_id}")
  public ResponseEntity<Employee> getEmpById(@PathVariable Long emp_id){
    return ResponseEntity.ok(employeeService.getEmpById(emp_id));
  }
  
  @DeleteMapping("/deleteEmp/{emp_id}")
  public ResponseEntity<String> deleteEmployeeById(@PathVariable Long emp_id){
    return ResponseEntity.ok(employeeService.deleteEmpById(emp_id));
  }
}