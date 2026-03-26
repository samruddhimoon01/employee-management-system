package com.example.employee.service;

import com.example.employee.model.Employee;
import com.example.employee.interfaces.EmployeeOperations;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService implements EmployeeOperations {

    List<Employee> list = new ArrayList<>();

    public void addEmployee(Employee e) {
        list.add(e);
    }

    public Employee getEmployee(int id) {
        for (Employee e : list) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        return list;
    }
}