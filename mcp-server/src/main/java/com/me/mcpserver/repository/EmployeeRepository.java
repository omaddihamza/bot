package com.me.mcpserver.repository;

import com.me.mcpserver.entities.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, Long> {
    Employee findByName(String keyword);
}
