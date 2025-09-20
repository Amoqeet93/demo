package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService{

    @Autowired
    private UserRepo userRepo;

    public EmployeeService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void addEmployee(Employee employee){
        userRepo.save(employee);
    }
}
