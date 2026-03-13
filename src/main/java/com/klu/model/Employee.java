package com.klu.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "emp2")
public class Employee {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String desig;
  private double sal;
  
  //many employees -> one department
  //fetchType = EAGER helps us to load dept details while loading emp details automatically
  @ManyToOne(fetch = FetchType.EAGER)
  //creating foreign key column in employee table with the name 'dept_id' which will
  //refereces to dept table
  @JoinColumn(name = "dept_id")
  private Department department;
}