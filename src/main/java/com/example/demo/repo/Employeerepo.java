package com.example.demo.repo;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface Employeerepo extends JpaRepository<Employee, Long> {
    Employee findByName(String name);
   
}
