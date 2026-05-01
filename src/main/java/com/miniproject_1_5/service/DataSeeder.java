package com.miniproject_1_5.service;

import com.miniproject_1_5.model.dto.Department;
import com.miniproject_1_5.model.dto.Employee;
import com.miniproject_1_5.repository.DepartmentRepository;
import com.miniproject_1_5.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    private DepartmentRepository deptRepo;
    @Autowired private EmployeeRepository empRepo;

    @Override
    public void run(String... args) throws Exception {
        Department d1 = new Department();
        d1.setName("IT"); d1.setLocation("Hanoi");
        deptRepo.save(d1);

        Employee e1 = new Employee();
        empRepo.save(e1);
    }
}
