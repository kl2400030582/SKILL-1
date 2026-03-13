
package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Department;
import com.klu.repo.DepartmentRepo;

@Service
public class DepartmentService {
  @Autowired
  private DepartmentRepo departmentRepo;
  
  //save department
  public Department saveDept(Department dept) {
    return departmentRepo.save(dept);
  }
  
  //get all dept
  public List<Department> getAll() {
    return departmentRepo.findAll();
  }
  
  //get dept based on id
  public Department getById(Long id) {
    return departmentRepo.findById(id).orElseThrow();
  }
  
  //remove dept based on id
  public String deleteDeptById(Long id) {
    departmentRepo.findById(id).orElseThrow();
    departmentRepo.deleteById(id);
    return "Deparment Deleted Successfully";
  }
}