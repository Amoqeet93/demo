package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employees") // MongoDB collection
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    private String id;   // MongoDB uses String/ObjectId by default
    private String name;
    private String address;

    public Employee(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
