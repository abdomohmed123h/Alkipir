package com.example.demo.Servece;

import com.example.demo.model.Employee;
import com.example.demo.repo.Employeerepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private Employeerepo employeeRepo;

    public Employee getEmployeeByUsername(String username) {
        return employeeRepo.findByName(username);
    }


}


