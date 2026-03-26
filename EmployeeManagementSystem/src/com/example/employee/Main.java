package com.example.employee;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        service.addEmployee(new Employee(1, "Samruddhi"));
        service.addEmployee(new Employee(2, "Riya"));

        System.out.println("All Employees:");
        for (Employee e : service.getAllEmployees()) {
            System.out.println(e);
        }
    }
}