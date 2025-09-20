package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.repository.UserRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MyControllerTest {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private UserRepo userRepo;

    @Test
    public void shouldCreateNewEmployeeEntry(){
        Employee emp = new Employee();
        emp.setName("Alice");

        ResponseEntity<String> response = testRestTemplate.postForEntity("/api/user", emp, String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo("EmployeeCreated");

        // Check MongoDB
        assertThat(userRepo.findAll())
                .extracting(Employee::getName)
                .contains("Alice");
    }



}