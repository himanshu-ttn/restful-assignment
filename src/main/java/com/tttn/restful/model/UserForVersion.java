package com.tttn.restful.model;

import com.fasterxml.jackson.annotation.JsonView;

public class UserForVersion {

    @JsonView(Views.Basic.class)
    private Long id;

    @JsonView(Views.Basic.class)
    private String name;

    @JsonView(Views.Enhanced.class)
    private String email;

    @JsonView(Views.Enhanced.class)
    private String password;

    public UserForVersion(Long id, String name, String email, String password) {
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
        return "UserForVersion{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
