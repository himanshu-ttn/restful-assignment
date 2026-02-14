package com.tttn.restful.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

//@JsonIgnoreProperties({"password"})
public class UserStatic {
    private Long id;
    private String name;
    private String email;

    @JsonIgnore
    private String password;

    public UserStatic(Long id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "UserFilter{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
