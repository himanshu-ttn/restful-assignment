package com.tttn.restful.controller;

import com.tttn.restful.model.User;
import com.tttn.restful.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class UserHateoasController {

    @GetMapping("/hateoas")
    public EntityModel<User> getUser() {

        User user = new User(1L, "Himanshu Verma", "test@tothenew.com");
        EntityModel<User> resource = EntityModel.of(user);

        resource.add(
                WebMvcLinkBuilder.linkTo(
                        WebMvcLinkBuilder.methodOn(UserHateoasController.class).getAllTopics()
                ).withRel("all-topics")
        );

        return resource;
    }

    @GetMapping("/topics")
    public List<String> getAllTopics() {
        return Arrays.asList("Spring", "Java", "HATEOAS", "REST");
    }

}
