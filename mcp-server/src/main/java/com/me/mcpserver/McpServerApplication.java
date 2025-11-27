package com.me.mcpserver;

import com.me.mcpserver.entities.Employee;
import com.me.mcpserver.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }

    @Bean
    CommandLineRunner start(EmployeeRepository employeeRepository){
        return args -> {
            Employee employee = new Employee(1L,"John Doe", 13.000, 7);
            employeeRepository.save(employee);
        };
    }
}
