package com.tttn.restful.service;

import com.tttn.restful.exception.EmployeeResourceNotFoundException;
import com.tttn.restful.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private Map<Long, Employee> employeeMap = new HashMap<Long, Employee>();

    EmployeeService() {
        employeeMap.put(1L, new Employee(1L, "Himanshu", 23));
        employeeMap.put(2L, new Employee(2L, "Tan", 25));
        employeeMap.put(3L, new Employee(3L, "Shiv", 19));
        employeeMap.put(4L, new Employee(4L, "kartik", 18));
    }

    public Employee addEmployee(Employee employee){
        employeeMap.put(employee.getId(), employee);
        return employee;
    }

    public Employee getEmployeeById(Long id){
        Employee tempEmpoyee = employeeMap.get(id);

        if(tempEmpoyee == null){
            throw new EmployeeResourceNotFoundException("Employee not found");
        }
        return tempEmpoyee;
    }

    public List<Employee> getAllEmployees(){
        return new ArrayList<>(employeeMap.values());
    }

    public Employee updateEmployee(Long id, Employee employee){
        Employee existingEmployee = employeeMap.get(id);

        if (existingEmployee == null) {
            throw new EmployeeResourceNotFoundException("Employee not found with id: " + id);
        }

        // Update fields
        existingEmployee.setName(employee.getName());
        existingEmployee.setAge(employee.getAge());

        employeeMap.put(id, existingEmployee);

        return existingEmployee;
    }

    public String deleteEmployee(Long id){
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeMap.remove(id);
        return "Employee deleted successfully";
    }
}
