package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Department;
import com.klu.model.Employee;
import com.klu.repo.DepartmentRepo;
import com.klu.repo.EmployeeRepo;

@Service
public class EmployeeService {
  @Autowired
  private EmployeeRepo employeeRepo;
  @Autowired
  private DepartmentRepo departmentRepo;
  
  //save employee along with dept_id
  public Employee saveEmp(Employee e,Long dept_id) {
    //step-1: find the department and get it based on dept_id
    Department dept = departmentRepo.findById(dept_id).orElseThrow();
    //step-2: set the departmnt in the existed employee e
    e.setDepartment(dept);
    //step-3: now store complete employee object into DB
    return employeeRepo.save(e);
  }
  
  //get all employees
  public List<Employee> getAllEmployees(){
    return employeeRepo.findAll();
  }
  
  //get employee based on id
  public Employee getEmpById(Long id) {
    return employeeRepo.findById(id).orElseThrow();
  }
  
  //remove employee based on id
  public String deleteEmpById(Long id) {
    employeeRepo.findById(id).orElseThrow();
    employeeRepo.deleteById(id);
    return "Employee Deleted Successfully";
  }
}