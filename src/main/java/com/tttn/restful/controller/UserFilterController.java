package com.tttn.restful.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.tttn.restful.model.UserDynamic;
import com.tttn.restful.model.UserStatic;
import com.tttn.restful.model.Views;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/filter")
public class UserFilterController {

    List<Object> userList = new ArrayList<>();

    public UserFilterController() {
        userList.add(new UserStatic(1L, "himanshu", "xyz@gmail.com", "12345678"));
        userList.add(new UserStatic(2L, "chappy", "xyz@gmail.com", "12345678"));
        userList.add(new UserStatic(3L, "verma", "xyz@gmail.com", "12345678"));
    }

    @PostMapping("/static/user")
    public UserStatic saveUser(@RequestBody UserStatic user) {
        userList.add(user);
        return user;  // password will NOT be returned
    }


    @PostMapping("/dynamic/user")
    @JsonView(Views.Public.class)
    public UserDynamic saveUser(@RequestBody UserDynamic user) {
        userList.add(user);
        return user;
    }
}
