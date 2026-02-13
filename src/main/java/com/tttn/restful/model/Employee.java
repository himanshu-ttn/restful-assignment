package com.tttn.restful.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class Employee {
    private Long id;

    @Size(min = 2, max = 50, message = "Name must be between 2-50")
    private String name;

    @Min(value = 14, message = "Age must be at least 18")
    @Max(value = 60, message = "Age must be less than 60")
    private int age;

    public Employee() {}

    public Employee(Long id, String name, int age) {
        this.id = id;
        this.name= name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
