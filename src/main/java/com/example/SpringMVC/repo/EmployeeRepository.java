package com.example.SpringMVC.repo;

import com.example.SpringMVC.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface EmployeeRepository  extends MongoRepository<Employee, String>{
}
