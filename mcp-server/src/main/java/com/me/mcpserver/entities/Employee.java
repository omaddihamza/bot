package com.me.mcpserver.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("employees")
 @Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Employee {
    @Id
    private Long id;
    private String name;
    private double salary;
    private int seniority;


}
