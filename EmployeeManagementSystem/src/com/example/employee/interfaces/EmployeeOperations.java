package com.example.employee.interfaces;


import com.example.employee.model.Employee;
import java.util.List;

public interface EmployeeOperations {

    void addEmployee(Employee e);

    Employee getEmployee(int id);

    List<Employee> getAllEmployees();
}

